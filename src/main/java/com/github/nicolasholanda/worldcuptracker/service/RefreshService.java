package com.github.nicolasholanda.worldcuptracker.service;

import com.github.nicolasholanda.worldcuptracker.client.WorldCupApiClient;
import com.github.nicolasholanda.worldcuptracker.mapper.GameMapper;
import com.github.nicolasholanda.worldcuptracker.mapper.GroupMapper;
import com.github.nicolasholanda.worldcuptracker.mapper.MatchTableMapper;
import com.github.nicolasholanda.worldcuptracker.mapper.StadiumMapper;
import com.github.nicolasholanda.worldcuptracker.mapper.TeamMapper;
import com.github.nicolasholanda.worldcuptracker.model.dto.MatchTableDto;
import com.github.nicolasholanda.worldcuptracker.model.entity.Game;
import com.github.nicolasholanda.worldcuptracker.model.entity.Group;
import com.github.nicolasholanda.worldcuptracker.model.entity.MatchTable;
import com.github.nicolasholanda.worldcuptracker.model.entity.Stadium;
import com.github.nicolasholanda.worldcuptracker.model.entity.Team;
import com.github.nicolasholanda.worldcuptracker.repository.GameRepository;
import com.github.nicolasholanda.worldcuptracker.repository.GroupRepository;
import com.github.nicolasholanda.worldcuptracker.repository.MatchTableRepository;
import com.github.nicolasholanda.worldcuptracker.repository.StadiumRepository;
import com.github.nicolasholanda.worldcuptracker.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jdbc.core.JdbcAggregateTemplate;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RefreshService {

    private final WorldCupApiClient apiClient;
    private final GroupRepository groupRepository;
    private final StadiumRepository stadiumRepository;
    private final TeamRepository teamRepository;
    private final GameRepository gameRepository;
    private final MatchTableRepository matchTableRepository;
    private final JdbcAggregateTemplate aggregateTemplate;
    private final TransactionTemplate transactionTemplate;
    private final GroupMapper groupMapper;
    private final StadiumMapper stadiumMapper;
    private final TeamMapper teamMapper;
    private final GameMapper gameMapper;
    private final MatchTableMapper matchTableMapper;
    private final GameUpdatePublisher gameUpdatePublisher;

    @Scheduled(fixedRateString = "${refresh.static.rate}")
    public void refreshStaticResources() {
        log.info("Refreshing static resources");
        runSafely("groups", this::refreshGroups);
        runSafely("stadiums", this::refreshStadiums);
        runSafely("teams", this::refreshTeams);
    }

    @Scheduled(fixedRateString = "${refresh.dynamic.rate}", initialDelayString = "${refresh.dynamic.initial-delay}")
    public void refreshDynamicResources() {
        log.info("Refreshing dynamic resources");
        runSafely("games", this::refreshGames);
        runSafely("match tables", this::refreshMatchTables);
    }

    void refreshGroups() {
        refresh("groups", apiClient::getGroups, groupMapper::toEntity, Group::getId, groupRepository);
    }

    void refreshStadiums() {
        refresh("stadiums", apiClient::getStadiums, stadiumMapper::toEntity, Stadium::getId, stadiumRepository);
    }

    void refreshTeams() {
        refresh("teams", apiClient::getTeams, teamMapper::toEntity, Team::getId, teamRepository);
    }

    void refreshGames() {
        refresh("games", apiClient::getGames, gameMapper::toEntity, Game::getId, gameRepository);
        gameUpdatePublisher.publish(gameRepository.findAll());
    }

    void refreshMatchTables() {
        List<MatchTable> entities = new ArrayList<>();
        for (Group group : groupRepository.findAll()) {
            MatchTableDto response = apiClient.getGroupByName(group.getName());
            if (response == null || response.getGroup() == null) {
                log.warn("No match table returned for group {}", group.getName());
                continue;
            }
            entities.add(matchTableMapper.toEntity(response));
        }
        sync("match tables", entities, MatchTable::getId, matchTableRepository);
    }

    private void runSafely(String resource, Runnable task) {
        try {
            transactionTemplate.executeWithoutResult(status -> task.run());
        } catch (Exception e) {
            log.error("Failed to refresh {}", resource, e);
        }
    }

    private <D, E> void refresh(String resource,
                                Supplier<List<D>> fetcher,
                                Function<D, E> mapper,
                                Function<E, String> idExtractor,
                                ListCrudRepository<E, String> repository) {
        List<E> entities = fetcher.get().stream().map(mapper).toList();
        sync(resource, entities, idExtractor, repository);
    }

    private <E> void sync(String resource,
                          List<E> entities,
                          Function<E, String> idExtractor,
                          ListCrudRepository<E, String> repository) {
        if (entities.isEmpty()) {
            log.warn("No {} returned, skipping refresh", resource);
            return;
        }
        Set<String> existingIds = repository.findAll().stream()
                .map(idExtractor)
                .collect(Collectors.toSet());
        Set<String> incomingIds = entities.stream()
                .map(idExtractor)
                .collect(Collectors.toSet());
        List<String> staleIds = existingIds.stream()
                .filter(id -> !incomingIds.contains(id))
                .toList();
        Map<Boolean, List<E>> entitiesByExistence = entities.stream()
                .collect(Collectors.partitioningBy(entity -> existingIds.contains(idExtractor.apply(entity))));
        repository.deleteAllById(staleIds);
        aggregateTemplate.updateAll(entitiesByExistence.get(true));
        aggregateTemplate.insertAll(entitiesByExistence.get(false));
        log.info("Refreshed {}: {} inserted, {} updated, {} deleted",
                resource,
                entitiesByExistence.get(false).size(),
                entitiesByExistence.get(true).size(),
                staleIds.size());
    }
}
