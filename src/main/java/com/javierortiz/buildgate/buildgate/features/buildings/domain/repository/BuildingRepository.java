package com.javierortiz.buildgate.buildgate.features.buildings.domain.repository;

import com.javierortiz.buildgate.buildgate.features.buildings.domain.model.Building;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.valueobjects.BuildingId;
import java.util.List;
import java.util.Optional;

public interface BuildingRepository {
    Building save(Building building);
    List<Building> findAll();
    Optional<Building> findById(BuildingId id);
    void deleteById(BuildingId id);
}