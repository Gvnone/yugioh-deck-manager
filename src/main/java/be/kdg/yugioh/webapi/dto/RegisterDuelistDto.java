package be.kdg.yugioh.webapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterDuelistDto(@NotBlank @Size(min = 2, max = 50) String name,
                                 @NotBlank @Email String email,
                                 @NotBlank @Size(min = 6, max = 50) String password) {
}
