package com.javierortiz.buildgate.buildgate.features.buildings.domain.valueobjects;

import java.util.UUID;

public class BuildingId {
    private final UUID value;

    private BuildingId(UUID value){
        this.value = value;
    }
    public static BuildingId generate(){
        return new BuildingId(UUID.randomUUID());
    }
    public static BuildingId from(UUID uuid){
        return new BuildingId(uuid);
    }
    public UUID getValue(){ return value; }
}