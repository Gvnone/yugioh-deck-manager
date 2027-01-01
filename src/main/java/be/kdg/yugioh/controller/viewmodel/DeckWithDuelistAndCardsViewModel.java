package be.kdg.yugioh.controller.viewmodel;

import java.time.LocalDate;
import java.util.List;

import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.DeckCard;

public record DeckWithDuelistAndCardsViewModel(int id,
                                               String name,
                                               String archetype,
                                               LocalDate createdOn,
                                               DuelistSummaryViewModel duelist,
                                               List<CardViewModel> cards,
                                               boolean canModify) {
    public static DeckWithDuelistAndCardsViewModel from(final Deck deck, final boolean canModify) {
        final List<CardViewModel> cards = deck.getDeckCards().stream()
            .map(DeckCard::getCard)
            .map(CardViewModel::from)
            .toList();
        return new DeckWithDuelistAndCardsViewModel(deck.getId(), deck.getName(), deck.getArchetype(),
            deck.getCreatedOn(), DuelistSummaryViewModel.from(deck.getDuelist()), cards, canModify);
    }

    public boolean hasCards() {
        return !cards.isEmpty();
    }
}
