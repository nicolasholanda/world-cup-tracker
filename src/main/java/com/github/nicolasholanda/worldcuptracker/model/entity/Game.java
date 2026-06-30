package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;

@Data
public class Game {

    private String id;
    private String mongoId;
    private String homeTeamId;
    private String awayTeamId;
    private String stadiumId;
    private String homeScore;
    private String awayScore;
    private String homeScorers;
    private String awayScorers;
    private String groupCode;
    private String matchday;
    private String localDate;
    private String persianDate;
    private String finished;
    private String timeElapsed;
    private String type;
    private String homeTeamNameEn;
    private String homeTeamNameFa;
    private String awayTeamNameEn;
    private String awayTeamNameFa;
}
