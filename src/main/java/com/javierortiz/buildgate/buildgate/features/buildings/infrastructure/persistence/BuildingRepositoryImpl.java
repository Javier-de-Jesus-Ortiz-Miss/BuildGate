package com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.persistence;

import com.javierortiz.buildgate.buildgate.features.buildings.domain.model.Building;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.repository.BuildingRepository;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.valueobjects.BuildingId;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.valueobjects.Name;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BuildingRepositoryImpl implements BuildingRepository {
    private final JpaBuildingRepository jpa;

    public BuildingRepositoryImpl(JpaBuildingRepository jpa){
        this.jpa = jpa;
    }

    @Override
    public Building save(Building building){
        BuildingEntity entity = new BuildingEntity();
        entity.setId(building.getId().getValue());
        entity.setName(building.getName().value());
        entity.setLocation(building.getLocation());
        entity.setCreatedAt(building.getCreatedAt());
        jpa.save(entity);
        return building;
    }

    @Override
    public List<Building> findAll(){
        return jpa.findAll().stream().map(this::map).collect(Collectors.toList());
    }

    @Override
    public Optional<Building> findById(BuildingId id){
        return jpa.findById(id.getValue()).map(this::map);
    }

    @Override
    public void deleteById(BuildingId id){
        jpa.deleteById(id.getValue());
    }

    private Building map(BuildingEntity e){
        return Building.restore(
                BuildingId.from(e.getId()),
                new Name(e.getName()),
                e.getLocation(),
                e.getCreatedAt()
        );
    }
}