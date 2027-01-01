package be.kdg.yugioh.controller.viewmodel;

import java.util.List;

import be.kdg.yugioh.domain.Duelist;
import be.kdg.yugioh.security.CustomUser;

public record DuelistsViewModel(List<DuelistViewModel> duelists) {
    public static DuelistsViewModel from(final List<Duelist> duelists, final CustomUser currentUser) {
        final boolean isAdmin = currentUser != null && currentUser.isAdmin();
        final int currentDuelistId = currentUser != null ? currentUser.getDuelistId() : -1;
        return new DuelistsViewModel(duelists.stream()
            .map(duelist -> DuelistViewModel.from(duelist, isAdmin, currentDuelistId))
            .toList());
    }

    public int getAmount() {
        return duelists.size();
    }
}
