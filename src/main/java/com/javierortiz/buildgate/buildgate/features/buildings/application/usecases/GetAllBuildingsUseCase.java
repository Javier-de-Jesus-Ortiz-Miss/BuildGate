package com.javierortiz.buildgate.buildgate.features.buildings.application.usecases;

import com.javierortiz.buildgate.buildgate.features.buildings.domain.model.Building;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.repository.BuildingRepository;
import java.util.List;

public class GetAllBuildingsUseCase {
    private final BuildingRepository repository;

    public GetAllBuildingsUseCase(BuildingRepository repository){
        this.repository = repository;
    }

    public List<Building> execute(){
        return repository.findAll();
    }
}