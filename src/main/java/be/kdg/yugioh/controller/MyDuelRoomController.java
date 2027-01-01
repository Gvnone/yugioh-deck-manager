package be.kdg.yugioh.controller;

import be.kdg.yugioh.controller.viewmodel.DuelistPrivateDetailsViewModel;
import be.kdg.yugioh.controller.viewmodel.DuelistPublicViewModel;
import be.kdg.yugioh.security.CustomUser;
import be.kdg.yugioh.service.DeckService;
import be.kdg.yugioh.service.DuelistService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/my-duel-room")
public class MyDuelRoomController {
    private final DuelistService duelistService;
    private final DeckService deckService;

    public MyDuelRoomController(final DuelistService duelistService, final DeckService deckService) {
        this.duelistService = duelistService;
        this.deckService = deckService;
    }

    @GetMapping
    public ModelAndView index(@AuthenticationPrincipal final CustomUser currentUser) {
        final var duelist = duelistService.get(currentUser.getDuelistId());
        final ModelAndView modelAndView = new ModelAndView("duelist/my-duel-room");
        modelAndView.addObject("duelist", DuelistPublicViewModel.from(duelist));
        modelAndView.addObject("privateDetails", DuelistPrivateDetailsViewModel.from(
            duelist, deckService.getDecksWithCardsForDuelist(duelist.getId())));
        return modelAndView;
    }
}
