package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;

@Data
public class Team {

    private String id;
    private String mongoId;
    private String nameEn;
    private String nameFa;
    private String flag;
    private String fifaCode;
    private String iso2;
    private String groupName;
}
