package be.kdg.yugioh.controller.viewmodel;

import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.domain.Rank;

public record DuelistPublicViewModel(int id,
                                     String name,
                                     Rank title,
                                     String imageUrl,
                                     int deckCount,
                                     int winRatePercent) {
    public static DuelistPublicViewModel from(final Duelist duelist) {
        return new DuelistPublicViewModel(
            duelist.getId(),
            duelist.getName(),
            duelist.getTitle(),
            duelist.getImageUrl(),
            duelist.getDecks() == null ? 0 : duelist.getDecks().size(),
            (int) Math.round(duelist.getWinRate() * 100)
        );
    }
}
