package be.kdg.yugioh.webapi.dto;

import be.kdg.yugioh.domain.Deck;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface DeckMapper {
    @Mapping(source = "duelist.id", target = "duelistId")
    @Mapping(source = "duelist.name", target = "duelistName")
    @Mapping(source = "duelist.imageUrl", target = "duelistImageUrl")
    DeckDto map(Deck deck);
}
