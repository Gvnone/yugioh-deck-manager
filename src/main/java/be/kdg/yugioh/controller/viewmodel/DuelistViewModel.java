package be.kdg.yugioh.controller.viewmodel;

import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.domain.Rank;

public record DuelistViewModel(int id, String name, Rank title, double winRate, String email, String imageUrl,
                               boolean canModify, boolean canRemove) {
    public static DuelistViewModel from(final Duelist duelist, final boolean isAdmin, final int currentDuelistId) {
        return new DuelistViewModel(
            duelist.getId(),
            duelist.getName(),
            duelist.getTitle(),
            duelist.getWinRate(),
            duelist.getEmail(),
            duelist.getImageUrl(),
            isAdmin,
            isAdmin && duelist.getId() != currentDuelistId
        );
    }
}
