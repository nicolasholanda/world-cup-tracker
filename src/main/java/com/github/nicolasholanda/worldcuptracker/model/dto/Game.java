package com.github.nicolasholanda.worldcuptracker.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.Instant;

@Data
public class Game {

    @JsonProperty("_id")
    private String id;

    @JsonProperty("home_team_id")
    private String homeTeamId;

    @JsonProperty("away_team_id")
    private String awayTeamId;

    @JsonProperty("home_score")
    private String homeScore;

    @JsonProperty("away_score")
    private String awayScore;

    @JsonProperty("home_scorers")
    private String homeScorers;

    @JsonProperty("away_scorers")
    private String awayScorers;

    private String group;
    private Integer matchday;

    @JsonProperty("local_date")
    private String localDate;

    @JsonProperty("persian_date")
    private String persianDate;

    @JsonProperty("stadium_id")
    private String stadiumId;

    private Instant date;
    private String finished;

    @JsonProperty("time_elapsed")
    private String timeElapsed;

    private String type;

    @JsonProperty("home_team_label")
    private String homeTeamLabel;

    @JsonProperty("away_team_label")
    private String awayTeamLabel;

    private String homeTeam;
    private String visitingTeam;
    private Instant createdAt;
}
