package be.kdg.yugioh.webapi.dto;

import java.util.List;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddDeckDto(@NotBlank @Size(min = 1, max = 25) String name,
                         @NotBlank @Size(min = 1, max = 25) String archetype,
                         List<@Min(1) Integer> cardIds) {
}
