package be.kdg.yugioh.webapi.dto;

import java.time.LocalDate;

public record DuelistDto(int id, String name, String title, double winRate, String imageUrl, String email,
                         LocalDate birthDate) {
}
