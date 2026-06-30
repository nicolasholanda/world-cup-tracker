package com.github.nicolasholanda.worldcuptracker.repository;

import com.github.nicolasholanda.worldcuptracker.model.entity.Game;
import org.springframework.data.repository.CrudRepository;

public interface GameRepository extends CrudRepository<Game, String> {
}
