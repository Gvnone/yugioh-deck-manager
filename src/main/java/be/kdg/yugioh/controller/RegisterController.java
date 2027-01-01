package be.kdg.yugioh.controller;

import be.kdg.yugioh.domain.exception.DuplicateEmailException;
import be.kdg.yugioh.service.DuelistService;
import be.kdg.yugioh.webapi.dto.RegisterDuelistDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/register")
public class RegisterController {
    private final DuelistService duelistService;

    public RegisterController(final DuelistService duelistService) {
        this.duelistService = duelistService;
    }

    @GetMapping
    public String registerForm(final Model model) {
        model.addAttribute("registerDuelist", new RegisterDuelistDto("", "", ""));
        return "register";
    }

    @PostMapping
    public String register(@Valid @ModelAttribute("registerDuelist") final RegisterDuelistDto registerDuelist,
                           final BindingResult bindingResult,
                           final RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "register";
        }
        try {
            duelistService.register(registerDuelist.name(), registerDuelist.email(), registerDuelist.password());
        } catch (final DuplicateEmailException e) {
            bindingResult.rejectValue("email", "duplicate", e.getMessage());
            return "register";
        }
        redirectAttributes.addFlashAttribute("registrationSuccess",
            "Account created. You can now log in with " + registerDuelist.email() + ".");
        return "redirect:/login";
    }
}
