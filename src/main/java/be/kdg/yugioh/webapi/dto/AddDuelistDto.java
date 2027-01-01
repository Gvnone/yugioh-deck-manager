package be.kdg.yugioh.webapi.dto;

import be.kdg.yugioh.domain.Rank;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AddDuelistDto(@NotBlank @Size(min = 1, max = 50) String name, @NotNull Rank title) {
}
