package com.github.nicolasholanda.worldcuptracker.model.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.MappedCollection;
import org.springframework.data.relational.core.mapping.Table;

import java.util.LinkedHashSet;
import java.util.Set;

@Data
@Table("match_tables")
public class MatchTable {

    @Id
    private String id;

    @Column("group_id")
    private String groupId;

    @MappedCollection(idColumn = "match_table_id")
    private Set<TeamStanding> teams = new LinkedHashSet<>();
}
