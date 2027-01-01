package be.kdg.yugioh.controller.viewmodel;

import java.util.List;

import be.kdg.yugioh.domain.Deck;

public record DecksViewModel(List<DeckWithDuelistAndCardsViewModel> decks) {
    public int getAmount() {
        return decks.size();
    }
}
