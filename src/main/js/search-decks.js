const searchForm = document.querySelector("#search-decks-form");
const searchField = document.querySelector("#search");
const searchFeedback = document.querySelector("#search-feedback");
const searchResultsWrapper = document.querySelector("#search-results-wrapper");
const searchResults = document.querySelector("#search-results");

function hideResults() {
  searchResults.replaceChildren();
  searchResultsWrapper.classList.add("d-none");
}

searchForm?.addEventListener("submit", async e => {
  e.preventDefault();
  const query = searchField.value.trim();
  searchFeedback.textContent = "";
  hideResults();

  try {
    const response = await fetch(`/api/decks?query=${encodeURIComponent(query)}`);
    if (!response.ok) {
      searchFeedback.textContent = "Something went wrong. Please try again.";
      return;
    }

    const decks = await response.json();
    if (decks.length === 0) {
      searchFeedback.textContent = "No decks were found.";
      return;
    }

    searchResults.innerHTML = decks.map(deck => `
      <tr>
        <td>#${deck.id}</td>
        <td><a href="/decks/${deck.id}">${deck.name}</a></td>
        <td><span class="badge rounded-pill text-bg-primary">${deck.archetype}</span></td>
        <td>
          <a href="/duelists/${deck.duelistId}" class="duelist-link">
            <img src="${deck.duelistImageUrl ?? "/image/404.jpg"}" alt="${deck.duelistName}"
                 class="duelist-avatar rounded-circle"
                 onerror="this.onerror=null;this.src='/image/404.jpg'">
            <span>${deck.duelistName}</span>
          </a>
        </td>
      </tr>
    `).join("");

    searchResultsWrapper.classList.remove("d-none");
  } catch {
    searchFeedback.textContent = "Could not reach the server. Please try again.";
  }
});
