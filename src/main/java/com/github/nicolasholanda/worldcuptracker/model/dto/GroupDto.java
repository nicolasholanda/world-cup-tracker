package com.github.nicolasholanda.worldcuptracker.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class GroupDto {

    @JsonProperty("_id")
    private String id;
    private String name;
    private String winner;
    private String runnerUp;
}
