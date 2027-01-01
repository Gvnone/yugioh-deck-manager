package be.kdg.yugioh.webapi.dto;

import java.time.LocalDate;

public record PatchDeckDto(String name, String archetype, LocalDate createdOn) {
}
