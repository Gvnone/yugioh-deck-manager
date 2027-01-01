package be.kdg.yugioh.webapi.dto;

import be.kdg.yugioh.domain.Card;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface CardMapper {
    CardDto map(Card card);
}
