package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("games")
public class Game {

    @Id
    private String id;

    @Column("mongo_id")
    private String mongoId;

    @Column("home_team_id")
    private String homeTeamId;

    @Column("away_team_id")
    private String awayTeamId;

    @Column("stadium_id")
    private String stadiumId;

    @Column("home_score")
    private String homeScore;

    @Column("away_score")
    private String awayScore;

    @Column("home_scorers")
    private String homeScorers;

    @Column("away_scorers")
    private String awayScorers;

    @Column("group_code")
    private String groupCode;

    private String matchday;

    @Column("local_date")
    private String localDate;

    @Column("persian_date")
    private String persianDate;

    private String finished;

    @Column("time_elapsed")
    private String timeElapsed;

    private String type;

    @Column("home_team_name_en")
    private String homeTeamNameEn;

    @Column("home_team_name_fa")
    private String homeTeamNameFa;

    @Column("away_team_name_en")
    private String awayTeamNameEn;

    @Column("away_team_name_fa")
    private String awayTeamNameFa;

    @Column("home_team_label")
    private String homeTeamLabel;

    @Column("away_team_label")
    private String awayTeamLabel;
}
