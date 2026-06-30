package com.github.nicolasholanda.worldcuptracker.client;

import com.github.nicolasholanda.worldcuptracker.model.dto.Game;
import com.github.nicolasholanda.worldcuptracker.model.dto.Group;
import com.github.nicolasholanda.worldcuptracker.model.dto.Stadium;
import com.github.nicolasholanda.worldcuptracker.model.dto.Team;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class WorldCupApiClient {

    private final RestClient restClient;

    public WorldCupApiClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<Group> getGroups() {
        GroupsEnvelope envelope = restClient.get()
                .uri("/get/groups")
                .retrieve()
                .body(GroupsEnvelope.class);
        return envelope == null || envelope.groups() == null ? List.of() : envelope.groups();
    }

    public Group getGroupById(String id) {
        GroupEnvelope envelope = restClient.get()
                .uri("/get/group/{id}", id)
                .retrieve()
                .body(GroupEnvelope.class);
        return envelope == null ? null : envelope.group();
    }

    public Group getGroupByName(String name) {
        GroupEnvelope envelope = restClient.get()
                .uri(builder -> builder.path("/get/group").queryParam("name", name).build())
                .retrieve()
                .body(GroupEnvelope.class);
        return envelope == null ? null : envelope.group();
    }

    public List<Team> getTeams() {
        TeamsEnvelope envelope = restClient.get()
                .uri("/get/teams")
                .retrieve()
                .body(TeamsEnvelope.class);
        return envelope == null || envelope.teams() == null ? List.of() : envelope.teams();
    }

    public List<Team> getTeamsByGroup(String groupLetter) {
        TeamsEnvelope envelope = restClient.get()
                .uri(builder -> builder.path("/get/teams").queryParam("group", groupLetter).build())
                .retrieve()
                .body(TeamsEnvelope.class);
        return envelope == null || envelope.teams() == null ? List.of() : envelope.teams();
    }

    public Team getTeamById(String id) {
        TeamEnvelope envelope = restClient.get()
                .uri("/get/team/{id}", id)
                .retrieve()
                .body(TeamEnvelope.class);
        return envelope == null ? null : envelope.team();
    }

    public Team getTeamByName(String name) {
        TeamEnvelope envelope = restClient.get()
                .uri(builder -> builder.path("/get/team").queryParam("name", name).build())
                .retrieve()
                .body(TeamEnvelope.class);
        return envelope == null ? null : envelope.team();
    }

    public List<Game> getGames() {
        GamesEnvelope envelope = restClient.get()
                .uri("/get/games")
                .retrieve()
                .body(GamesEnvelope.class);
        return envelope == null || envelope.games() == null ? List.of() : envelope.games();
    }

    public Game getGameById(String id) {
        GameEnvelope envelope = restClient.get()
                .uri("/get/game/{id}", id)
                .retrieve()
                .body(GameEnvelope.class);
        return envelope == null ? null : envelope.game();
    }

    public List<Stadium> getStadiums() {
        StadiumsEnvelope envelope = restClient.get()
                .uri("/get/stadiums")
                .retrieve()
                .body(StadiumsEnvelope.class);
        return envelope == null || envelope.stadiums() == null ? List.of() : envelope.stadiums();
    }

    public Stadium getStadiumById(String id) {
        StadiumEnvelope envelope = restClient.get()
                .uri("/get/stadium/{id}", id)
                .retrieve()
                .body(StadiumEnvelope.class);
        return envelope == null ? null : envelope.stadium();
    }

    private record GroupEnvelope(Group group) {}
    private record GroupsEnvelope(List<Group> groups) {}
    private record TeamEnvelope(Team team) {}
    private record TeamsEnvelope(List<Team> teams) {}
    private record GameEnvelope(Game game) {}
    private record GamesEnvelope(List<Game> games) {}
    private record StadiumEnvelope(Stadium stadium) {}
    private record StadiumsEnvelope(List<Stadium> stadiums) {}
}
