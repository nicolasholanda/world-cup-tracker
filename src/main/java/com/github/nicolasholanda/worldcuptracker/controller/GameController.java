package com.github.nicolasholanda.worldcuptracker.controller;

import com.github.nicolasholanda.worldcuptracker.model.entity.Game;
import com.github.nicolasholanda.worldcuptracker.model.entity.Team;
import com.github.nicolasholanda.worldcuptracker.service.GameUpdatePublisher;
import com.github.nicolasholanda.worldcuptracker.service.WorldCupService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class GameController {

    private final WorldCupService worldCupService;
    private final GameUpdatePublisher gameUpdatePublisher;

    @QueryMapping
    public List<Game> games(@Argument String group,
                            @Argument String matchday,
                            @Argument String type,
                            @Argument Boolean finished) {
        return worldCupService.games(group, matchday, type, finished);
    }

    @QueryMapping
    public Game game(@Argument String id) {
        return worldCupService.game(id);
    }

    @SubscriptionMapping
    public Flux<List<Game>> liveGames() {
        return gameUpdatePublisher.stream();
    }

    @SchemaMapping
    public String group(Game game) {
        return game.getGroupCode();
    }

    @SchemaMapping(typeName = "Team")
    public String name(Team team) {
        return team.getNameEn();
    }

    @BatchMapping
    public Map<Game, Team> homeTeam(List<Game> games) {
        return resolveTeams(games, Game::getHomeTeamId);
    }

    @BatchMapping
    public Map<Game, Team> awayTeam(List<Game> games) {
        return resolveTeams(games, Game::getAwayTeamId);
    }

    private Map<Game, Team> resolveTeams(List<Game> games, Function<Game, String> idExtractor) {
        Set<String> teamIds = games.stream()
                .map(idExtractor)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        Map<String, Team> teams = worldCupService.teamsByIds(teamIds);
        return games.stream()
                .filter(game -> teams.containsKey(idExtractor.apply(game)))
                .collect(Collectors.toMap(Function.identity(), game -> teams.get(idExtractor.apply(game))));
    }
}
