package be.kdg.yugioh.webapi.dto;

import java.time.LocalDate;

import be.kdg.yugioh.domain.Rank;

public record PatchDuelistDto(String name, Rank title, Double winRate, String email, LocalDate birthDate) {
}
