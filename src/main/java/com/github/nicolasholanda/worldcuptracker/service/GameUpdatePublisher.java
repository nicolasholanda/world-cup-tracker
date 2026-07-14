package com.github.nicolasholanda.worldcuptracker.service;

import com.github.nicolasholanda.worldcuptracker.model.entity.Game;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.List;

@Component
public class GameUpdatePublisher {

    private final Sinks.Many<List<Game>> sink = Sinks.many().multicast().directBestEffort();

    public void publish(List<Game> games) {
        sink.tryEmitNext(games);
    }

    public Flux<List<Game>> stream() {
        return sink.asFlux();
    }
}
