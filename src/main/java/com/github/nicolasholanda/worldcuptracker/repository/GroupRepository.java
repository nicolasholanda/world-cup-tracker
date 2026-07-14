package com.github.nicolasholanda.worldcuptracker.repository;

import com.github.nicolasholanda.worldcuptracker.model.entity.Group;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface GroupRepository extends ListCrudRepository<Group, String> {

    Optional<Group> findByName(String name);
}
