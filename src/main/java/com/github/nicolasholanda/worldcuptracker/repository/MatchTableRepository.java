package com.github.nicolasholanda.worldcuptracker.repository;

import com.github.nicolasholanda.worldcuptracker.model.entity.MatchTable;
import org.springframework.data.repository.CrudRepository;

public interface MatchTableRepository extends CrudRepository<MatchTable, String> {
}
