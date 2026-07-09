package com.github.nicolasholanda.worldcuptracker.mapper;

import com.github.nicolasholanda.worldcuptracker.model.dto.TeamDto;
import com.github.nicolasholanda.worldcuptracker.model.entity.Team;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TeamMapper {

    @Mapping(source = "groups", target = "groupName")
    Team toEntity(TeamDto dto);
}
