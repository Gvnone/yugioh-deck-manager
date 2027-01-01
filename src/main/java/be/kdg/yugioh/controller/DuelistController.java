package be.kdg.yugioh.controller;

import be.kdg.yugioh.controller.viewmodel.DuelistPrivateDetailsViewModel;
import be.kdg.yugioh.controller.viewmodel.DuelistPublicViewModel;
import be.kdg.yugioh.controller.viewmodel.DuelistsViewModel;
import be.kdg.yugioh.security.CustomUser;
import be.kdg.yugioh.service.DeckService;
import be.kdg.yugioh.service.DuelistService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/duelists")
public class DuelistController {
    private final DuelistService duelistService;
    private final DeckService deckService;

    public DuelistController(final DuelistService duelistService, final DeckService deckService) {
        this.duelistService = duelistService;
        this.deckService = deckService;
    }

    @GetMapping
    public ModelAndView index(@AuthenticationPrincipal final CustomUser customUser) {
        final ModelAndView modelAndView = new ModelAndView("duelist/index");
        modelAndView.addObject("duelists", DuelistsViewModel.from(duelistService.getAll(), customUser));
        modelAndView.addObject("currentDuelistId", customUser != null ? customUser.getDuelistId() : -1);
        return modelAndView;
    }

    @GetMapping("/{id}")
    public ModelAndView get(@PathVariable("id") final int id,
                            @AuthenticationPrincipal final CustomUser customUser) {
        final ModelAndView modelAndView = new ModelAndView("duelist/duelist");
        final var duelist = duelistService.get(id);
        modelAndView.addObject("duelist", DuelistPublicViewModel.from(duelist));
        if (customUser != null && (customUser.getDuelistId() == id || customUser.isAdmin())) {
            modelAndView.addObject("privateDetails", DuelistPrivateDetailsViewModel.from(
                duelist, deckService.getDecksWithCardsForDuelist(duelist.getId())));
        }
        modelAndView.addObject("canModify", customUser != null && customUser.isAdmin());
        return modelAndView;
    }
}
