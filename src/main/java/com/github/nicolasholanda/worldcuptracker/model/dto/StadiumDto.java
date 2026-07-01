package com.github.nicolasholanda.worldcuptracker.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class StadiumDto {

    private String id;

    @JsonProperty("_id")
    private String mongoId;

    @JsonProperty("name_en")
    private String nameEn;

    @JsonProperty("name_fa")
    private String nameFa;

    @JsonProperty("fifa_name")
    private String fifaName;

    @JsonProperty("city_en")
    private String cityEn;

    @JsonProperty("city_fa")
    private String cityFa;

    @JsonProperty("country_en")
    private String countryEn;

    @JsonProperty("country_fa")
    private String countryFa;

    private Integer capacity;
    private String region;
}
