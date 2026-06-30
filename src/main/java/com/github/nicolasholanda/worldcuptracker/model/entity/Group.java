package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("groups")
public class Group {

    @Id
    private String id;
    private String name;

    @Column("winner_team_id")
    private String winnerTeamId;

    @Column("runner_up_team_id")
    private String runnerUpTeamId;
}
