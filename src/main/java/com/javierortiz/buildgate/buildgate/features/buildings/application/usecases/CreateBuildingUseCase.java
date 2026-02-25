package com.javierortiz.buildgate.buildgate.features.buildings.application.usecases;

import com.javierortiz.buildgate.buildgate.features.buildings.application.dto.CreateBuildingRequest;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.model.Building;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.repository.BuildingRepository;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.valueobjects.Name;

public class CreateBuildingUseCase {
    private final BuildingRepository repository;

    public CreateBuildingUseCase(BuildingRepository repository){
        this.repository = repository;
    }

    public void execute(CreateBuildingRequest request){
        Building building = Building.create(new Name(request.name()), request.location());
        repository.save(building);
    }
}