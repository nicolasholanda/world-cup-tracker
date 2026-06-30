package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("stadiums")
public class Stadium {

    @Id
    private String id;

    @Column("mongo_id")
    private String mongoId;

    @Column("name_en")
    private String nameEn;

    @Column("name_fa")
    private String nameFa;

    @Column("fifa_name")
    private String fifaName;

    @Column("city_en")
    private String cityEn;

    @Column("city_fa")
    private String cityFa;

    @Column("country_en")
    private String countryEn;

    @Column("country_fa")
    private String countryFa;

    private Integer capacity;
    private String region;
}
