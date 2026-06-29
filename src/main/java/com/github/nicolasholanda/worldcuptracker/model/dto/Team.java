package com.github.nicolasholanda.worldcuptracker.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class Team {

    @JsonProperty("_id")
    private String id;
    private String name;
    private String flag;
    private String group;
    private List<String> games;
}
