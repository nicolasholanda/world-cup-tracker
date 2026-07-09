package com.github.nicolasholanda.worldcuptracker.mapper;

import com.github.nicolasholanda.worldcuptracker.model.dto.MatchTableDto;
import com.github.nicolasholanda.worldcuptracker.model.entity.MatchTable;
import com.github.nicolasholanda.worldcuptracker.model.entity.TeamStanding;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MatchTableMapper {

    @Mapping(source = "group.id", target = "id")
    @Mapping(source = "group.id", target = "groupId")
    MatchTable toEntity(MatchTableDto dto);

    TeamStanding toTeamStanding(MatchTableDto.TeamStandingDto dto);
}
