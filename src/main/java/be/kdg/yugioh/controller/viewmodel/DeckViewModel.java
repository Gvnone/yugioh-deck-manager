package be.kdg.yugioh.controller.viewmodel;

import java.time.LocalDate;

import be.kdg.yugioh.domain.Deck;

public record DeckViewModel(int id,
                            String name,
                            String archetype,
                            LocalDate createdOn,
                            int duelistId,
                            String duelistName,
                            boolean canModify) {
    public static DeckViewModel from(final Deck deck, final boolean canModify) {
        return new DeckViewModel(deck.getId(), deck.getName(), deck.getArchetype(), deck.getCreatedOn(),
            deck.getDuelist().getId(), deck.getDuelist().getName(), canModify);
    }
}
