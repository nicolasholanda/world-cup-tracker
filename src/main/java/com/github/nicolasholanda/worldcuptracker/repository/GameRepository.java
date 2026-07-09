package com.github.nicolasholanda.worldcuptracker.repository;

import com.github.nicolasholanda.worldcuptracker.model.entity.Game;
import org.springframework.data.repository.ListCrudRepository;

public interface GameRepository extends ListCrudRepository<Game, String> {
}
