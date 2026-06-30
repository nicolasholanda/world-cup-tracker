package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;

@Data
public class TeamStanding {

    private String matchTableId;
    private String teamId;
    private Integer matchesPlayed;
    private Integer wins;
    private Integer draws;
    private Integer losses;
    private Integer goalsFor;
    private Integer goalsAgainst;
    private Integer goalDifference;
    private Integer points;
}
