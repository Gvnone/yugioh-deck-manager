package be.kdg.yugioh.controller;

import java.io.IOException;

import be.kdg.yugioh.controller.viewmodel.DeckViewModel;
import be.kdg.yugioh.controller.viewmodel.DeckWithDuelistAndCardsViewModel;
import be.kdg.yugioh.controller.viewmodel.DecksViewModel;
import be.kdg.yugioh.controller.viewmodel.CardViewModel;
import be.kdg.yugioh.security.CustomUser;
import be.kdg.yugioh.service.CardService;
import be.kdg.yugioh.service.DeckService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/decks")
public class DeckController {
    private final DeckService deckService;
    private final CardService cardService;

    public DeckController(final DeckService deckService, final CardService cardService) {
        this.deckService = deckService;
        this.cardService = cardService;
    }

    @GetMapping
    public ModelAndView index(@AuthenticationPrincipal final CustomUser customUser) {
        final ModelAndView modelAndView = new ModelAndView("deck/index");
        final var decks = deckService.getAll()
            .stream()
            .map(deck -> DeckWithDuelistAndCardsViewModel.from(deck,
                customUser != null && deckService.canModify(customUser.getDuelistId(), deck.getId())))
            .toList();
        modelAndView.addObject("decks", new DecksViewModel(decks));
        modelAndView.addObject("cards", cardService.getAll().stream().map(CardViewModel::from).toList());
        return modelAndView;
    }

    @GetMapping("/{id}")
    public ModelAndView details(@PathVariable final int id,
                                @AuthenticationPrincipal final CustomUser customUser) {
        final ModelAndView modelAndView = new ModelAndView("deck/details");
        modelAndView.addObject("deck", DeckViewModel.from(deckService.getById(id),
            customUser != null && deckService.canModify(customUser.getDuelistId(), id)));
        return modelAndView;
    }

    @GetMapping("/search")
    public String search() {
        return "deck/search";
    }

    @GetMapping("/import")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ModelAndView importDecks() {
        final ModelAndView modelAndView = new ModelAndView("deck/import");
        modelAndView.getModel().put("inProgress", false);
        return modelAndView;
    }

    @PostMapping("/import")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ModelAndView importDecks(@RequestParam("decksCsv") final MultipartFile file) throws IOException {
        deckService.importDecks(file.getInputStream());
        final ModelAndView modelAndView = new ModelAndView("deck/import");
        modelAndView.getModel().put("inProgress", true);
        return modelAndView;
    }
}
