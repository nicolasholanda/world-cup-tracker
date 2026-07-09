package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("team_standings")
public class TeamStanding {

    @Column("team_id")
    private String teamId;

    @Column("matches_played")
    private Integer matchesPlayed;

    private Integer wins;
    private Integer draws;
    private Integer losses;

    @Column("goals_for")
    private Integer goalsFor;

    @Column("goals_against")
    private Integer goalsAgainst;

    @Column("goal_difference")
    private Integer goalDifference;

    private Integer points;
}
