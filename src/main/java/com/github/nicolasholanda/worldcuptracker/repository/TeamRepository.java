package com.github.nicolasholanda.worldcuptracker.repository;

import com.github.nicolasholanda.worldcuptracker.model.entity.Team;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface TeamRepository extends ListCrudRepository<Team, String> {

    List<Team> findByGroupName(String groupName);
}
