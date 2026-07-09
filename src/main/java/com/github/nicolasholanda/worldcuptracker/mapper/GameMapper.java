package com.github.nicolasholanda.worldcuptracker.mapper;

import com.github.nicolasholanda.worldcuptracker.model.dto.GameDto;
import com.github.nicolasholanda.worldcuptracker.model.entity.Game;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GameMapper {

    @Mapping(source = "group", target = "groupCode")
    Game toEntity(GameDto dto);
}
