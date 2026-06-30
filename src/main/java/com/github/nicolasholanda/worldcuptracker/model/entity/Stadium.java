package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;

@Data
public class Stadium {

    private String id;
    private String mongoId;
    private String nameEn;
    private String nameFa;
    private String fifaName;
    private String cityEn;
    private String cityFa;
    private String countryEn;
    private String countryFa;
    private Integer capacity;
    private String region;
}
