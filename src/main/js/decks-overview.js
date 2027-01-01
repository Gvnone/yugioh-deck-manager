import { animate } from "animejs";
import Joi from "joi";
import { csrfHeaderName, csrfToken } from "./csrf.js";

function updateDeckCount(delta) {
  const decksTitle = document.querySelector("h1");
  const currentCount = parseInt(decksTitle.getAttribute("data-deck-count"), 10);
  const newCount = currentCount + delta;
  decksTitle.setAttribute("data-deck-count", "" + newCount);
  decksTitle.textContent = `Decks (${newCount})`;
}

function enterEditMode(row) {
  const nameInput = row.querySelector(".deck-name");
  const archetypeInput = row.querySelector(".deck-archetype");
  nameInput.value = row.querySelector(".deck-detail-link").textContent;
  archetypeInput.value = row.querySelector(".deck-archetype-badge").textContent;

  row.querySelector(".deck-name-display").classList.add("d-none");
  row.querySelector(".deck-archetype-display").classList.add("d-none");
  nameInput.classList.remove("d-none");
  archetypeInput.classList.remove("d-none");
  row.querySelector(".deck-actions-view").classList.add("d-none");
  row.querySelector(".deck-actions-edit").classList.remove("d-none");
}

function exitEditMode(row) {
  row.querySelector(".deck-name-display").classList.remove("d-none");
  row.querySelector(".deck-archetype-display").classList.remove("d-none");
  row.querySelector(".deck-name").classList.add("d-none");
  row.querySelector(".deck-archetype").classList.add("d-none");
  row.querySelector(".deck-actions-view").classList.remove("d-none");
  row.querySelector(".deck-actions-edit").classList.add("d-none");
}

function bindRowButtons(row) {
  const deckId = row.id.replace("deck-", "");

  row.querySelector(".edit-deck-button")?.addEventListener("click", () => {
    enterEditMode(row);
  });

  row.querySelector(".cancel-edit-deck-button")?.addEventListener("click", () => {
    exitEditMode(row);
  });

  row.querySelector(".remove-deck-button")?.addEventListener("click", async () => {
    const response = await fetch(`/api/decks/${deckId}`, {
      method: "DELETE",
      headers: {
        [csrfHeaderName]: csrfToken,
      },
    });
    if (response.status === 204) {
      animate(row, {
        opacity: 0.0,
        ease: "linear",
        duration: 600,
        onComplete: function() {
          row.remove();
          updateDeckCount(-1);
        },
      });
    }
  });

  row.querySelector(".save-deck-button")?.addEventListener("click", async () => {
    const name = row.querySelector(".deck-name").value;
    const archetype = row.querySelector(".deck-archetype").value;
    const response = await fetch(`/api/decks/${deckId}`, {
      method: "PATCH",
      body: JSON.stringify({ name, archetype }),
      headers: {
        "Accept": "application/json",
        "Content-Type": "application/json",
        [csrfHeaderName]: csrfToken,
      },
    });
    if (response.ok) {
      const updatedDeck = await response.json();
      row.querySelector(".deck-detail-link").textContent = updatedDeck.name;
      row.querySelector(".deck-archetype-badge").textContent = updatedDeck.archetype;
      exitEditMode(row);
    } else {
      alert("An error occurred");
    }
  });
}

function createDeckRow(deck, cards) {
  const cardsHtml = cards.length === 0
    ? "<i class=\"text-muted\">No cards in deck</i>"
    : `<div class="deck-card-images deck-card-images--inline">${
      cards.map(card => `<figure class="deck-card-thumb mb-0 text-center">
        <img src="${card.imageUrl}" alt="${card.name}" title="${card.name}" class="rounded"
             onerror="this.onerror=null;this.src='/image/404.jpg'">
      </figure>`).join("")
    }</div>`;
  const row = document.createElement("tr");
  row.id = `deck-${deck.id}`;
  row.innerHTML = `
        <td>#${deck.id}</td>
        <td>
            <span class="deck-name-display">
                <a class="deck-detail-link" href="/decks/${deck.id}">${deck.name}</a>
            </span>
            <input type="text" class="form-control form-control-sm deck-name d-none" value="${deck.name}">
        </td>
        <td>
            <span class="deck-archetype-display">
                <span class="badge rounded-pill text-bg-primary deck-archetype-badge">${deck.archetype}</span>
            </span>
            <input type="text" class="form-control form-control-sm deck-archetype d-none" value="${deck.archetype}">
        </td>
        <td>
            <a href="/duelists/${deck.duelistId}" class="duelist-link">
                <img src="${deck.duelistImageUrl ?? '/image/404.jpg'}" alt="${deck.duelistName}" class="duelist-avatar rounded-circle"
                     onerror="this.onerror=null;this.src='/image/404.jpg'">
                <span>${deck.duelistName}</span>
            </a>
        </td>
        <td>${cardsHtml}</td>
        <td class="align-middle text-center">
            <div class="deck-actions-view d-flex gap-1 justify-content-center">
                <button type="button" class="btn btn-sm btn-outline-primary edit-deck-button" data-deck-id="${deck.id}">Edit</button>
                <button type="button" class="btn btn-sm btn-danger remove-deck-button" data-deck-id="${deck.id}">Remove</button>
            </div>
            <div class="deck-actions-edit d-none d-flex gap-1 justify-content-center">
                <button type="button" class="btn btn-sm btn-primary save-deck-button" data-deck-id="${deck.id}">Save</button>
                <button type="button" class="btn btn-sm btn-secondary cancel-edit-deck-button" data-deck-id="${deck.id}">Cancel</button>
            </div>
        </td>
    `;
  return row;
}

document.querySelectorAll("table tbody tr[id^=\"deck-\"]").forEach(bindRowButtons);

const errorMessages = document.querySelector("#error-messages");
const addDeckSchema = Joi.object({
  name: Joi.string().min(1).max(25).required(),
  archetype: Joi.string().min(1).max(25).required(),
  cardIds: Joi.array().items(Joi.number().integer().min(1)),
});

const addDeckForm = document.querySelector("#add-deck-form");
const showAddDeckButton = document.querySelector("#show-add-deck-form");
const cancelAddDeckButton = document.querySelector("#cancel-add-deck");
const submitButton = addDeckForm?.querySelector("button[type=\"submit\"]");

function showAddDeckForm() {
  showAddDeckButton?.classList.add("d-none");
  addDeckForm?.classList.remove("d-none");
  document.querySelector("#name")?.focus();
}

function hideAddDeckForm() {
  addDeckForm?.classList.add("d-none");
  showAddDeckButton?.classList.remove("d-none");
  addDeckForm?.reset();
  errorMessages.innerHTML = "";
}

showAddDeckButton?.addEventListener("click", showAddDeckForm);
cancelAddDeckButton?.addEventListener("click", hideAddDeckForm);

addDeckForm?.addEventListener("submit", async (e) => {
  e.preventDefault();
  const nameInput = document.querySelector("#name");
  const archetypeInput = document.querySelector("#archetype");
  const selectedCards = Array.from(document.querySelectorAll(".deck-card-checkbox:checked")).map(checkbox => ({
    id: Number(checkbox.value),
    name: checkbox.dataset.cardName,
    imageUrl: checkbox.dataset.cardImageUrl || "/image/404.jpg",
  }));
  const formData = {
    name: nameInput.value,
    archetype: archetypeInput.value,
    cardIds: selectedCards.map(card => card.id),
  };
  const result = addDeckSchema.validate(formData, { abortEarly: false });
  if (result.error) {
    errorMessages.innerHTML = `<ul>${result.error.details.map(detail => `<li>${detail.message}</li>`).join("")}</ul>`;
    return;
  }
  errorMessages.innerHTML = "";
  submitButton.disabled = true;
  const response = await fetch("/api/decks", {
    method: "POST",
    body: JSON.stringify(formData),
    headers: {
      "Accept": "application/json",
      "Content-Type": "application/json",
      [csrfHeaderName]: csrfToken,
    },
  });
  submitButton.disabled = false;
  if (response.ok) {
    const createdDeck = await response.json();
    const tbody = document.querySelector("table tbody");
    const row = createDeckRow(createdDeck, selectedCards);
    tbody.appendChild(row);
    bindRowButtons(row);
    hideAddDeckForm();
    updateDeckCount(1);
  } else {
    alert("An error occurred");
  }
});
