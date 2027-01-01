package be.kdg.yugioh.controller;

import be.kdg.yugioh.domain.exception.NotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice(basePackageClasses = DeckController.class)
public class ErrorHandler {
    @ExceptionHandler(NotFoundException.class)
    public ModelAndView handleNotFoundException(final NotFoundException e) {
        final ModelAndView modelAndView = new ModelAndView("not-found");
        modelAndView.addObject("message", e.getMessage());
        return modelAndView;
    }
}
