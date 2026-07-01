package com.github.nicolasholanda.worldcuptracker.client;

import com.github.nicolasholanda.worldcuptracker.model.dto.GameDto;
import com.github.nicolasholanda.worldcuptracker.model.dto.GroupDto;
import com.github.nicolasholanda.worldcuptracker.model.dto.MatchTableDto;
import com.github.nicolasholanda.worldcuptracker.model.dto.StadiumDto;
import com.github.nicolasholanda.worldcuptracker.model.dto.TeamDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class WorldCupApiClient {

    private final RestClient restClient;

    public WorldCupApiClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<GroupDto> getGroups() {
        GroupsEnvelope envelope = restClient.get()
                .uri("/get/groups")
                .retrieve()
                .body(GroupsEnvelope.class);
        return envelope == null || envelope.groups() == null ? List.of() : envelope.groups();
    }

    public MatchTableDto getGroupByName(String name) {
        return restClient.get()
                .uri(builder -> builder.path("/get/group").queryParam("name", name).build())
                .retrieve()
                .body(MatchTableDto.class);
    }

    public List<TeamDto> getTeams() {
        TeamsEnvelope envelope = restClient.get()
                .uri("/get/teams")
                .retrieve()
                .body(TeamsEnvelope.class);
        return envelope == null || envelope.teams() == null ? List.of() : envelope.teams();
    }

    public List<TeamDto> getTeamsByGroup(String groupLetter) {
        TeamsEnvelope envelope = restClient.get()
                .uri(builder -> builder.path("/get/teams").queryParam("group", groupLetter).build())
                .retrieve()
                .body(TeamsEnvelope.class);
        return envelope == null || envelope.teams() == null ? List.of() : envelope.teams();
    }

    public TeamDto getTeamById(String id) {
        TeamEnvelope envelope = restClient.get()
                .uri("/get/team/{id}", id)
                .retrieve()
                .body(TeamEnvelope.class);
        return envelope == null ? null : envelope.team();
    }

    public TeamDto getTeamByName(String name) {
        TeamEnvelope envelope = restClient.get()
                .uri(builder -> builder.path("/get/team").queryParam("name", name).build())
                .retrieve()
                .body(TeamEnvelope.class);
        return envelope == null ? null : envelope.team();
    }

    public List<GameDto> getGames() {
        GamesEnvelope envelope = restClient.get()
                .uri("/get/games")
                .retrieve()
                .body(GamesEnvelope.class);
        return envelope == null || envelope.games() == null ? List.of() : envelope.games();
    }

    public GameDto getGameById(String id) {
        GameEnvelope envelope = restClient.get()
                .uri("/get/game/{id}", id)
                .retrieve()
                .body(GameEnvelope.class);
        return envelope == null ? null : envelope.game();
    }

    public List<StadiumDto> getStadiums() {
        StadiumsEnvelope envelope = restClient.get()
                .uri("/get/stadiums")
                .retrieve()
                .body(StadiumsEnvelope.class);
        return envelope == null || envelope.stadiums() == null ? List.of() : envelope.stadiums();
    }

    public StadiumDto getStadiumById(String id) {
        StadiumEnvelope envelope = restClient.get()
                .uri("/get/stadium/{id}", id)
                .retrieve()
                .body(StadiumEnvelope.class);
        return envelope == null ? null : envelope.stadium();
    }

    private record GroupsEnvelope(List<GroupDto> groups) {}
    private record TeamEnvelope(TeamDto team) {}
    private record TeamsEnvelope(List<TeamDto> teams) {}
    private record GameEnvelope(GameDto game) {}
    private record GamesEnvelope(List<GameDto> games) {}
    private record StadiumEnvelope(StadiumDto stadium) {}
    private record StadiumsEnvelope(List<StadiumDto> stadiums) {}
}
