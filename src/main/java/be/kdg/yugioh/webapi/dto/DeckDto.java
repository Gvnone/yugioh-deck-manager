package be.kdg.yugioh.webapi.dto;

import java.time.LocalDate;

public record DeckDto(int id, String name, String archetype, LocalDate createdOn, int duelistId, String duelistName, String duelistImageUrl) {
}
