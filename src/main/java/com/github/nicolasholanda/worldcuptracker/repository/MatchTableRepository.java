package com.github.nicolasholanda.worldcuptracker.repository;

import com.github.nicolasholanda.worldcuptracker.model.entity.MatchTable;
import org.springframework.data.repository.ListCrudRepository;

public interface MatchTableRepository extends ListCrudRepository<MatchTable, String> {
}
