package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("teams")
public class Team {

    @Id
    private String id;

    @Column("mongo_id")
    private String mongoId;

    @Column("name_en")
    private String nameEn;

    @Column("name_fa")
    private String nameFa;

    private String flag;

    @Column("fifa_code")
    private String fifaCode;

    private String iso2;

    @Column("group_name")
    private String groupName;
}
