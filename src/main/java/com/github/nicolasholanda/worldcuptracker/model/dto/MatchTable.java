package com.github.nicolasholanda.worldcuptracker.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class MatchTable {

    @JsonProperty("_id")
    private String id;
    private String group;
    private List<TeamStanding> teams;

    @Data
    public static class TeamStanding {

        @JsonProperty("team_id")
        private String teamId;

        @JsonProperty("mp")
        private Integer matchesPlayed;

        @JsonProperty("w")
        private Integer wins;

        @JsonProperty("d")
        private Integer draws;

        @JsonProperty("l")
        private Integer losses;

        @JsonProperty("gf")
        private Integer goalsFor;

        @JsonProperty("ga")
        private Integer goalsAgainst;

        @JsonProperty("gd")
        private Integer goalDifference;

        @JsonProperty("pts")
        private Integer points;
    }
}
