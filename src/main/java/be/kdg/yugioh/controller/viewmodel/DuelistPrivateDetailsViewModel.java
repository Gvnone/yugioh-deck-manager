package be.kdg.yugioh.controller.viewmodel;

import java.time.LocalDate;
import java.util.List;

import be.kdg.yugioh.domain.Deck;
import be.kdg.yugioh.domain.Duelist;

public record DuelistPrivateDetailsViewModel(LocalDate birthDate,
                                             double winRate,
                                             String email,
                                             List<DeckWithCardsViewModel> decks) {
    public static DuelistPrivateDetailsViewModel from(final Duelist duelist, final List<Deck> decksWithCards) {
        final List<DeckWithCardsViewModel> decks = decksWithCards.stream()
            .map(DeckWithCardsViewModel::from)
            .toList();
        return new DuelistPrivateDetailsViewModel(
            duelist.getBirthDate(),
            duelist.getWinRate(),
            duelist.getEmail(),
            decks
        );
    }

    public boolean hasDecks() {
        return !decks.isEmpty();
    }
}
