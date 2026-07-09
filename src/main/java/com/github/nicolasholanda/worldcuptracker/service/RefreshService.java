package com.github.nicolasholanda.worldcuptracker.service;

import com.github.nicolasholanda.worldcuptracker.client.WorldCupApiClient;
import com.github.nicolasholanda.worldcuptracker.mapper.GameMapper;
import com.github.nicolasholanda.worldcuptracker.mapper.GroupMapper;
import com.github.nicolasholanda.worldcuptracker.mapper.MatchTableMapper;
import com.github.nicolasholanda.worldcuptracker.mapper.StadiumMapper;
import com.github.nicolasholanda.worldcuptracker.mapper.TeamMapper;
import com.github.nicolasholanda.worldcuptracker.model.dto.MatchTableDto;
import com.github.nicolasholanda.worldcuptracker.model.entity.Group;
import com.github.nicolasholanda.worldcuptracker.model.entity.MatchTable;
import com.github.nicolasholanda.worldcuptracker.repository.GameRepository;
import com.github.nicolasholanda.worldcuptracker.repository.GroupRepository;
import com.github.nicolasholanda.worldcuptracker.repository.MatchTableRepository;
import com.github.nicolasholanda.worldcuptracker.repository.StadiumRepository;
import com.github.nicolasholanda.worldcuptracker.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jdbc.core.JdbcAggregateTemplate;
import org.springframework.data.repository.CrudRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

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
    private final GroupMapper groupMapper;
    private final StadiumMapper stadiumMapper;
    private final TeamMapper teamMapper;
    private final GameMapper gameMapper;
    private final MatchTableMapper matchTableMapper;

    @Scheduled(fixedRate = 21_600_000L)
    public void refreshStaticResources() {
        log.info("Refreshing static resources");
        refreshGroups();
        refreshStadiums();
        refreshTeams();
    }

    @Scheduled(fixedRate = 300_000L, initialDelay = 30_000L)
    public void refreshDynamicResources() {
        log.info("Refreshing dynamic resources");
        refreshGames();
        refreshMatchTables();
    }

    void refreshGroups() {
        apiClient.getGroups().stream()
                .map(groupMapper::toEntity)
                .forEach(entity -> upsert(entity, entity.getId(), groupRepository));
    }

    void refreshStadiums() {
        apiClient.getStadiums().stream()
                .map(stadiumMapper::toEntity)
                .forEach(entity -> upsert(entity, entity.getId(), stadiumRepository));
    }

    void refreshTeams() {
        apiClient.getTeams().stream()
                .map(teamMapper::toEntity)
                .forEach(entity -> upsert(entity, entity.getId(), teamRepository));
    }

    void refreshGames() {
        apiClient.getGames().stream()
                .map(gameMapper::toEntity)
                .forEach(entity -> upsert(entity, entity.getId(), gameRepository));
    }

    void refreshMatchTables() {
        for (Group group : groupRepository.findAll()) {
            MatchTableDto response = apiClient.getGroupByName(group.getName());
            if (response == null || response.getGroup() == null) {
                continue;
            }
            MatchTable entity = matchTableMapper.toEntity(response);
            upsert(entity, entity.getId(), matchTableRepository);
        }
    }

    private <T> void upsert(T entity, String id, CrudRepository<T, String> repository) {
        if (repository.existsById(id)) {
            aggregateTemplate.update(entity);
        } else {
            aggregateTemplate.insert(entity);
        }
    }
}
