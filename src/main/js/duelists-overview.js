import { animate } from "animejs";
import Joi from "joi";
import { csrfHeaderName, csrfToken } from "./csrf.js";

const main = document.querySelector("main.container");
const isAdmin = main?.dataset.isAdmin === "true";
const currentDuelistId = parseInt(main?.dataset.currentDuelistId ?? "-1", 10);

const RANKS = ["Creator", "Champion", "Professional", "Rookie", "FormerChampion"];

function titleSelectOptions(selected) {
  return RANKS.map(
    rank => `<option value="${rank}"${rank === selected ? " selected" : ""}>${rank}</option>`,
  ).join("");
}

function updateDuelistCount(delta) {
  const title = document.querySelector("h1");
  const currentCount = parseInt(title.getAttribute("data-duelist-count"), 10);
  const newCount = currentCount + delta;
  title.setAttribute("data-duelist-count", "" + newCount);
  title.textContent = `Duelists (${newCount})`;
}

function formatWinRate(winRate) {
  return `${Math.round(winRate * 100)}%`;
}

function enterEditMode(row) {
  row.querySelector(".duelist-name-display")?.classList.add("d-none");
  row.querySelector(".duelist-name")?.classList.remove("d-none");
  row.querySelector(".duelist-title-display")?.classList.add("d-none");
  row.querySelector(".duelist-title")?.classList.remove("d-none");
  row.querySelector(".duelist-email-display")?.classList.add("d-none");
  row.querySelector(".duelist-email")?.classList.remove("d-none");
  row.querySelector(".duelist-winrate-display")?.classList.add("d-none");
  row.querySelector(".duelist-winrate")?.classList.remove("d-none");
  row.querySelector(".duelist-actions-view")?.classList.add("d-none");
  row.querySelector(".duelist-actions-edit")?.classList.remove("d-none");
}

function exitEditMode(row) {
  row.querySelector(".duelist-name-display")?.classList.remove("d-none");
  row.querySelector(".duelist-name")?.classList.add("d-none");
  row.querySelector(".duelist-title-display")?.classList.remove("d-none");
  row.querySelector(".duelist-title")?.classList.add("d-none");
  row.querySelector(".duelist-email-display")?.classList.remove("d-none");
  row.querySelector(".duelist-email")?.classList.add("d-none");
  row.querySelector(".duelist-winrate-display")?.classList.remove("d-none");
  row.querySelector(".duelist-winrate")?.classList.add("d-none");
  row.querySelector(".duelist-actions-view")?.classList.remove("d-none");
  row.querySelector(".duelist-actions-edit")?.classList.add("d-none");
}

function bindRowActions(row) {
  const duelistId = row.id.replace("duelist-", "");

  row.querySelector(".edit-duelist-button")?.addEventListener("click", () => {
    row.querySelector(".duelist-name").value = row.querySelector(".duelist-name-text").textContent;
    row.querySelector(".duelist-title").value = row.querySelector(".duelist-title-display").textContent;
    const emailLink = row.querySelector(".duelist-email-display a");
    row.querySelector(".duelist-email").value = emailLink?.textContent ?? "";
    row.querySelector(".duelist-winrate").value = parseInt(
      row.querySelector(".duelist-winrate-display").textContent,
      10,
    );
    enterEditMode(row);
  });

  row.querySelector(".cancel-edit-duelist-button")?.addEventListener("click", () => {
    exitEditMode(row);
  });

  row.querySelector(".remove-duelist-button")?.addEventListener("click", async () => {
    const response = await fetch(`/api/duelists/${duelistId}`, {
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
        onComplete() {
          row.remove();
          updateDuelistCount(-1);
        },
      });
    } else {
      alert("An error occurred");
    }
  });

  row.querySelector(".save-duelist-button")?.addEventListener("click", async () => {
    const name = row.querySelector(".duelist-name").value.trim();
    const title = row.querySelector(".duelist-title").value;
    const email = row.querySelector(".duelist-email").value.trim();
    const winRatePercent = parseInt(row.querySelector(".duelist-winrate").value, 10);
    const response = await fetch(`/api/duelists/${duelistId}`, {
      method: "PATCH",
      headers: {
        "Accept": "application/json",
        "Content-Type": "application/json",
        [csrfHeaderName]: csrfToken,
      },
      body: JSON.stringify({
        name,
        title,
        email,
        winRate: winRatePercent / 100,
      }),
    });
    if (!response.ok) {
      alert("An error occurred");
      return;
    }

    const updated = await response.json();
    row.querySelector(".duelist-name-text").textContent = updated.name;
    row.querySelector(".duelist-title-display").textContent = updated.title;
    row.querySelector(".duelist-winrate-display").textContent = formatWinRate(updated.winRate);
    const emailDisplay = row.querySelector(".duelist-email-display");
    emailDisplay.innerHTML = updated.email
      ? `<a href="mailto:${updated.email}">${updated.email}</a>`
      : "<i class=\"text-muted\">—</i>";
    exitEditMode(row);
  });
}

function createDuelistRow(duelist) {
  const row = document.createElement("tr");
  row.id = `duelist-${duelist.id}`;
  const emailCell = isAdmin
    ? `<td>
            <span class="duelist-email-display">${duelist.email
              ? `<a href="mailto:${duelist.email}">${duelist.email}</a>`
              : "<i class=\"text-muted\">—</i>"}</span>
            <input type="email" class="form-control form-control-sm duelist-email d-none" value="${duelist.email ?? ""}">
        </td>`
    : "";
  const actionsCell = isAdmin
    ? `<td class="align-middle text-center">
            <div class="duelist-actions-view d-flex gap-1 justify-content-center">
                <button type="button" class="btn btn-sm btn-outline-primary edit-duelist-button">Edit</button>
                ${duelist.id !== currentDuelistId ? "<button type=\"button\" class=\"btn btn-sm btn-danger remove-duelist-button\">Remove</button>" : ""}
            </div>
            <div class="duelist-actions-edit d-none d-flex gap-1 justify-content-center">
                <button type="button" class="btn btn-sm btn-primary save-duelist-button">Save</button>
                <button type="button" class="btn btn-sm btn-secondary cancel-edit-duelist-button">Cancel</button>
            </div>
        </td>`
    : "";
  row.innerHTML = `
        <td>#${duelist.id}</td>
        <td>
            <span class="duelist-name-display">
                <a href="/duelists/${duelist.id}" class="duelist-link">
                    <img src="${duelist.imageUrl ?? "/image/404.jpg"}" alt="${duelist.name}"
                         class="duelist-avatar rounded-circle"
                         onerror="this.onerror=null;this.src='/image/404.jpg'">
                    <span class="duelist-name-text">${duelist.name}</span>
                </a>
            </span>
            <input type="text" class="form-control form-control-sm duelist-name d-none" value="${duelist.name}">
        </td>
        <td>
            <span class="duelist-title-display">${duelist.title}</span>
            <select class="form-select form-select-sm duelist-title d-none">${titleSelectOptions(duelist.title)}</select>
        </td>
        ${emailCell}
        <td>
            <span class="duelist-winrate-display">${formatWinRate(duelist.winRate)}</span>
            <input type="number" class="form-control form-control-sm duelist-winrate d-none" min="0" max="100" step="1"
                   value="${Math.round(duelist.winRate * 100)}">
        </td>
        ${actionsCell}
    `;
  return row;
}

document.querySelectorAll("table tbody tr[id^=\"duelist-\"]").forEach(bindRowActions);

const errorMessages = document.querySelector("#error-messages");
const addDuelistSchema = Joi.object({
  name: Joi.string().min(1).max(50).required(),
  title: Joi.string().required(),
});

const addDuelistForm = document.querySelector("#add-duelist-form");
const showAddDuelistButton = document.querySelector("#show-add-duelist-form");
const cancelAddDuelistButton = document.querySelector("#cancel-add-duelist");
const submitButton = addDuelistForm?.querySelector("button[type=\"submit\"]");

function showAddDuelistForm() {
  showAddDuelistButton?.classList.add("d-none");
  addDuelistForm?.classList.remove("d-none");
  document.querySelector("#name")?.focus();
}

function hideAddDuelistForm() {
  addDuelistForm?.classList.add("d-none");
  showAddDuelistButton?.classList.remove("d-none");
  addDuelistForm?.reset();
  errorMessages.innerHTML = "";
}

showAddDuelistButton?.addEventListener("click", showAddDuelistForm);
cancelAddDuelistButton?.addEventListener("click", hideAddDuelistForm);

addDuelistForm?.addEventListener("submit", async e => {
  e.preventDefault();
  const nameInput = document.querySelector("#name");
  const titleInput = document.querySelector("#title");
  const formData = { name: nameInput.value, title: titleInput.value };
  const result = addDuelistSchema.validate(formData, { abortEarly: false });
  if (result.error) {
    errorMessages.innerHTML = `<ul>${result.error.details.map(detail => `<li>${detail.message}</li>`).join("")}</ul>`;
    return;
  }
  errorMessages.innerHTML = "";
  submitButton.disabled = true;
  const response = await fetch("/api/duelists", {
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
    const createdDuelist = await response.json();
    const tbody = document.querySelector("table tbody");
    const row = createDuelistRow(createdDuelist);
    tbody.appendChild(row);
    bindRowActions(row);
    hideAddDuelistForm();
    updateDuelistCount(1);
  } else {
    alert("An error occurred");
  }
});
