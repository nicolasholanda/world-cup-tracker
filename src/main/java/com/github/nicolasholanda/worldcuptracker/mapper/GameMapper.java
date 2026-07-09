package com.github.nicolasholanda.worldcuptracker.mapper;

import com.github.nicolasholanda.worldcuptracker.model.dto.GameDto;
import com.github.nicolasholanda.worldcuptracker.model.entity.Game;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface GameMapper {

    @Mapping(source = "group", target = "groupCode")
    @Mapping(source = "homeTeamId", target = "homeTeamId", qualifiedByName = "teamIdOrNull")
    @Mapping(source = "awayTeamId", target = "awayTeamId", qualifiedByName = "teamIdOrNull")
    Game toEntity(GameDto dto);

    @Named("teamIdOrNull")
    static String teamIdOrNull(String teamId) {
        return "0".equals(teamId) ? null : teamId;
    }
}
