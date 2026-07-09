package com.github.nicolasholanda.worldcuptracker.mapper;

import com.github.nicolasholanda.worldcuptracker.model.dto.GroupDto;
import com.github.nicolasholanda.worldcuptracker.model.entity.Group;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    @Mapping(source = "winner", target = "winnerTeamId")
    @Mapping(source = "runnerUp", target = "runnerUpTeamId")
    Group toEntity(GroupDto dto);
}
