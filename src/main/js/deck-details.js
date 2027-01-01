import { csrfHeaderName, csrfToken } from "./csrf.js";

const main = document.querySelector("main.container");
const deckId = main?.dataset.deckId;
const cardsList = document.querySelector("#deck-cards");

async function loadCards() {
  if (!cardsList || !deckId) {
    return;
  }

  try {
    const response = await fetch(`/api/decks/${deckId}/cards`);
    if (!response.ok) {
      cardsList.innerHTML = "<p class=\"text-danger mb-0\">There was an error</p>";
      return;
    }

    const data = await response.json();
    if (data.length === 0) {
      cardsList.innerHTML = "<i class=\"text-muted\">No cards in this deck</i>";
      return;
    }

    cardsList.innerHTML = data.map(
      card => `<figure class="deck-card-thumb mb-0 text-center">
        <img src="${card.imageUrl}" alt="${card.name}" class="rounded"
             title="${card.name}"
             onerror="this.onerror=null;this.src='/image/404.jpg'">
        <figcaption class="small">${card.name}</figcaption>
      </figure>`,
    ).join("");
  } catch {
    cardsList.innerHTML = "<p class=\"text-danger mb-0\">There was an error</p>";
  }
}

loadCards();

const deckHeader = document.querySelector("#deck-header");
const editDeckButton = document.querySelector("#edit-deck-button");
const editDeckForm = document.querySelector("#edit-deck-form");
const cancelEditDeckButton = document.querySelector("#cancel-edit-deck-button");
const deckTitle = document.querySelector("#deck-title");
const deckNameValue = document.querySelector("#deck-name-value");
const deckArchetypeValue = document.querySelector("#deck-archetype-value");
const editDeckNameInput = document.querySelector("#edit-deck-name");
const editDeckArchetypeInput = document.querySelector("#edit-deck-archetype");
const editDeckCreatedOnInput = document.querySelector("#edit-deck-created-on");
const deckCreatedOnValue = document.querySelector("#deck-created-on-value");

function showEditForm() {
  editDeckForm?.classList.remove("d-none");
  deckHeader?.classList.add("d-none");
  editDeckNameInput?.focus();
}

function hideEditForm() {
  editDeckForm?.classList.add("d-none");
  deckHeader?.classList.remove("d-none");
}

editDeckButton?.addEventListener("click", showEditForm);
cancelEditDeckButton?.addEventListener("click", hideEditForm);

editDeckForm?.addEventListener("submit", async e => {
  e.preventDefault();
  const name = editDeckNameInput.value.trim();
  const archetype = editDeckArchetypeInput.value.trim();
  const payload = { name, archetype };
  if (editDeckCreatedOnInput) {
    payload.createdOn = editDeckCreatedOnInput.value;
  }
  const response = await fetch(`/api/decks/${deckId}`, {
    method: "PATCH",
    headers: {
      "Content-Type": "application/json",
      "Accept": "application/json",
      [csrfHeaderName]: csrfToken,
    },
    body: JSON.stringify(payload),
  });
  if (!response.ok) {
    alert("Error updating deck");
    return;
  }

  const updatedDeck = await response.json();
  deckTitle.textContent = updatedDeck.name;
  deckNameValue.textContent = updatedDeck.name;
  deckArchetypeValue.textContent = updatedDeck.archetype;
  if (deckCreatedOnValue && updatedDeck.createdOn) {
    deckCreatedOnValue.textContent = updatedDeck.createdOn;
  }
  document.title = updatedDeck.name;
  hideEditForm();
});
