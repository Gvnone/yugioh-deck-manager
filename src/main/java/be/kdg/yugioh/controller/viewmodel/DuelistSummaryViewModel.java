package be.kdg.yugioh.controller.viewmodel;

import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.domain.Rank;

public record DuelistSummaryViewModel(int id, String name, Rank title, double winRate, String imageUrl) {
    public static DuelistSummaryViewModel from(final Duelist duelist) {
        return new DuelistSummaryViewModel(
            duelist.getId(),
            duelist.getName(),
            duelist.getTitle(),
            duelist.getWinRate(),
            duelist.getImageUrl()
        );
    }
}
