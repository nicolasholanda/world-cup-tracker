CREATE TABLE groups (
    id VARCHAR PRIMARY KEY,
    name VARCHAR NOT NULL UNIQUE,
    winner_team_id VARCHAR,
    runner_up_team_id VARCHAR
);

CREATE TABLE stadiums (
    id VARCHAR PRIMARY KEY,
    mongo_id VARCHAR NOT NULL UNIQUE,
    name_en VARCHAR,
    name_fa VARCHAR,
    fifa_name VARCHAR,
    city_en VARCHAR,
    city_fa VARCHAR,
    country_en VARCHAR,
    country_fa VARCHAR,
    capacity INTEGER,
    region VARCHAR
);

CREATE TABLE teams (
    id VARCHAR PRIMARY KEY,
    mongo_id VARCHAR NOT NULL UNIQUE,
    name_en VARCHAR,
    name_fa VARCHAR,
    flag VARCHAR,
    fifa_code VARCHAR,
    iso2 VARCHAR,
    group_name VARCHAR REFERENCES groups(name)
);

CREATE TABLE games (
    id VARCHAR PRIMARY KEY,
    mongo_id VARCHAR NOT NULL UNIQUE,
    home_team_id VARCHAR REFERENCES teams(id),
    away_team_id VARCHAR REFERENCES teams(id),
    stadium_id VARCHAR REFERENCES stadiums(id),
    home_score VARCHAR,
    away_score VARCHAR,
    home_scorers TEXT,
    away_scorers TEXT,
    group_code VARCHAR,
    matchday VARCHAR,
    local_date VARCHAR,
    persian_date VARCHAR,
    finished VARCHAR,
    time_elapsed VARCHAR,
    type VARCHAR,
    home_team_name_en VARCHAR,
    home_team_name_fa VARCHAR,
    away_team_name_en VARCHAR,
    away_team_name_fa VARCHAR,
    home_team_label VARCHAR,
    away_team_label VARCHAR
);

CREATE TABLE match_tables (
    id VARCHAR PRIMARY KEY,
    group_id VARCHAR NOT NULL REFERENCES groups(id)
);

CREATE TABLE team_standings (
    match_table_id VARCHAR NOT NULL REFERENCES match_tables(id),
    team_id VARCHAR NOT NULL REFERENCES teams(id),
    matches_played INTEGER,
    wins INTEGER,
    draws INTEGER,
    losses INTEGER,
    goals_for INTEGER,
    goals_against INTEGER,
    goal_difference INTEGER,
    points INTEGER,
    PRIMARY KEY (match_table_id, team_id)
);
