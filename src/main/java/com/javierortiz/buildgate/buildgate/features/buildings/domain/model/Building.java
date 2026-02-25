package com.javierortiz.buildgate.buildgate.features.buildings.domain.model;

import com.javierortiz.buildgate.buildgate.features.buildings.domain.valueobjects.BuildingId;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.valueobjects.Name;
import java.time.Instant;

public class Building {
    private final BuildingId id;
    private final Name name;
    private final String location;
    private final Instant createdAt;

    private Building(BuildingId id, Name name, String location, Instant createdAt){
        this.id = id;
        this.name = name;
        this.location = location;
        this.createdAt = createdAt;
    }

    public static Building create(Name name, String location){
        return new Building(BuildingId.generate(), name, location, Instant.now());
    }

    public static Building restore(BuildingId id, Name name, String location, Instant createdAt){
        return new Building(id, name, location, createdAt);
    }

    public BuildingId getId() {
        return id;
    }
    public Name getName() {
        return name;
    }
    public String getLocation() {
        return location;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
}