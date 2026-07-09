package com.github.nicolasholanda.worldcuptracker.repository;

import com.github.nicolasholanda.worldcuptracker.model.entity.Stadium;
import org.springframework.data.repository.ListCrudRepository;

public interface StadiumRepository extends ListCrudRepository<Stadium, String> {
}
