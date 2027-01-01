package be.kdg.yugioh.controller.viewmodel;

import java.time.LocalDate;
import java.util.List;

import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.DeckCard;

public record DeckWithCardsViewModel(int id,
                                     String name,
                                     String archetype,
                                     LocalDate createdOn,
                                     List<CardViewModel> cards) {
    public static DeckWithCardsViewModel from(final Deck deck) {
        final List<CardViewModel> cards = deck.getDeckCards().stream()
            .map(DeckCard::getCard)
            .map(CardViewModel::from)
            .toList();
        return new DeckWithCardsViewModel(deck.getId(), deck.getName(), deck.getArchetype(), deck.getCreatedOn(), cards);
    }

    public boolean hasCards() {
        return !cards.isEmpty();
    }
}
