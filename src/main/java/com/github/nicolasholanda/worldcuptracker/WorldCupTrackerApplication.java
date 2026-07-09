package com.github.nicolasholanda.worldcuptracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class WorldCupTrackerApplication {

    static void main(String[] args) {
        SpringApplication.run(WorldCupTrackerApplication.class, args);
    }
}
