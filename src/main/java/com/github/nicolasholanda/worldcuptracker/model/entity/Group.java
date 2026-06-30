package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;

@Data
public class Group {

    private String id;
    private String name;
    private String winnerTeamId;
    private String runnerUpTeamId;
}
