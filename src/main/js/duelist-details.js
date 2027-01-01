import { csrfHeaderName, csrfToken } from "./csrf.js";

const main = document.querySelector("main.container");
const duelistId = main?.dataset.duelistId;
const duelistHeader = document.querySelector("#duelist-header");
const editDuelistButton = document.querySelector("#edit-duelist-button");
const editDuelistForm = document.querySelector("#edit-duelist-form");
const cancelEditDuelistButton = document.querySelector("#cancel-edit-duelist-button");
const duelistTitle = document.querySelector("#duelist-title");
const duelistNameValue = document.querySelector("#duelist-name-value");
const duelistTitleValue = document.querySelector("#duelist-title-value");
const duelistWinrateValue = document.querySelector("#duelist-winrate-value");
const duelistBirthDateValue = document.querySelector("#duelist-birth-date-value");
const duelistEmailValue = document.querySelector("#duelist-email-value");
const editDuelistNameInput = document.querySelector("#edit-duelist-name");
const editDuelistTitleInput = document.querySelector("#edit-duelist-title");
const editDuelistWinrateInput = document.querySelector("#edit-duelist-winrate");
const editDuelistBirthDateInput = document.querySelector("#edit-duelist-birth-date");
const editDuelistEmailInput = document.querySelector("#edit-duelist-email");

function showEditForm() {
  editDuelistForm?.classList.remove("d-none");
  duelistHeader?.classList.add("d-none");
  editDuelistNameInput?.focus();
}

function hideEditForm() {
  editDuelistForm?.classList.add("d-none");
  duelistHeader?.classList.remove("d-none");
}

editDuelistButton?.addEventListener("click", showEditForm);
cancelEditDuelistButton?.addEventListener("click", hideEditForm);

editDuelistForm?.addEventListener("submit", async e => {
  e.preventDefault();
  const payload = {
    name: editDuelistNameInput.value.trim(),
    title: editDuelistTitleInput.value,
    winRate: parseInt(editDuelistWinrateInput.value, 10) / 100,
  };
  if (editDuelistBirthDateInput) {
    payload.birthDate = editDuelistBirthDateInput.value;
  }
  if (editDuelistEmailInput) {
    payload.email = editDuelistEmailInput.value.trim();
  }

  const response = await fetch(`/api/duelists/${duelistId}`, {
    method: "PATCH",
    headers: {
      "Content-Type": "application/json",
      "Accept": "application/json",
      [csrfHeaderName]: csrfToken,
    },
    body: JSON.stringify(payload),
  });
  if (!response.ok) {
    alert("Error updating duelist");
    return;
  }

  const updated = await response.json();
  duelistTitle.textContent = updated.name;
  duelistNameValue.textContent = updated.name;
  duelistTitleValue.textContent = updated.title;
  duelistWinrateValue.textContent = `${Math.round(updated.winRate * 1000) / 10}%`;
  if (duelistBirthDateValue && updated.birthDate) {
    duelistBirthDateValue.textContent = updated.birthDate;
  }
  if (duelistEmailValue) {
    duelistEmailValue.innerHTML = updated.email
      ? `<a href="mailto:${updated.email}">${updated.email}</a>`
      : "<i class=\"text-muted\">—</i>";
  }
  document.title = updated.name;
  hideEditForm();
});
