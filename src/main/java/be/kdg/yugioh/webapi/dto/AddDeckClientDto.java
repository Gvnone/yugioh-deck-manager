package be.kdg.yugioh.webapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddDeckClientDto(@NotBlank @Size(min = 1, max = 25) String name,
                               @NotBlank @Size(min = 1, max = 25) String archetype,
                               @Min(1) int duelistId) {
}
