package com.github.nicolasholanda.worldcuptracker.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TeamDto {

    private String id;

    @JsonProperty("_id")
    private String mongoId;

    @JsonProperty("name_en")
    private String nameEn;

    @JsonProperty("name_fa")
    private String nameFa;

    private String flag;

    @JsonProperty("fifa_code")
    private String fifaCode;

    private String iso2;
    private String groups;
}
