package com.github.nicolasholanda.worldcuptracker.mapper;

import com.github.nicolasholanda.worldcuptracker.model.dto.StadiumDto;
import com.github.nicolasholanda.worldcuptracker.model.entity.Stadium;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StadiumMapper {

    Stadium toEntity(StadiumDto dto);
}
