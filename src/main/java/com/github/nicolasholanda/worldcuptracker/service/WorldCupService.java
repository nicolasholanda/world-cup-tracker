package com.github.nicolasholanda.worldcuptracker.service;

import com.github.nicolasholanda.worldcuptracker.model.entity.Game;
import com.github.nicolasholanda.worldcuptracker.model.entity.Team;
import com.github.nicolasholanda.worldcuptracker.repository.GameRepository;
import com.github.nicolasholanda.worldcuptracker.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorldCupService {

    private final TeamRepository teamRepository;
    private final GameRepository gameRepository;

    public List<Game> games(String group, String matchday, String type, Boolean finished) {
        return gameRepository.findAll().stream()
                .filter(game -> group == null || group.equalsIgnoreCase(game.getGroupCode()))
                .filter(game -> matchday == null || matchday.equals(game.getMatchday()))
                .filter(game -> type == null || type.equalsIgnoreCase(game.getType()))
                .filter(game -> finished == null || finished == Boolean.parseBoolean(game.getFinished()))
                .toList();
    }

    public Game game(String id) {
        return gameRepository.findById(id).orElse(null);
    }

    public Map<String, Team> teamsByIds(Collection<String> ids) {
        return teamRepository.findAllById(ids).stream()
                .collect(Collectors.toMap(Team::getId, Function.identity()));
    }
}
