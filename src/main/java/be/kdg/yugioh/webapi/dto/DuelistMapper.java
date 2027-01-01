package be.kdg.yugioh.webapi.dto;

import be.kdg.yugioh.domain.Duelist;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface DuelistMapper {
    @Mapping(target = "title", expression = "java(duelist.getTitle().name())")
    DuelistDto toDuelistDto(Duelist duelist);
}
