package be.kdg.yugioh.webapi.dto;

import be.kdg.yugioh.domain.Attribute;
import be.kdg.yugioh.domain.CardType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AddCardClientDto(@NotBlank @Size(min = 1, max = 50) String name,
                               @Min(0) int attack,
                               @Min(0) int defense,
                               @Min(0) @Max(12) int level,
                               @NotNull Attribute attribute,
                               @NotNull CardType cardType,
                               @Size(max = 50) String artist,
                               @Size(max = 255) String imageUrl) {
}
