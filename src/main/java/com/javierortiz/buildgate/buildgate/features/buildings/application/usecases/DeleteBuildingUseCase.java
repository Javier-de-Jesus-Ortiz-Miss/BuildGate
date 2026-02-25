package com.javierortiz.buildgate.buildgate.features.buildings.application.usecases;

import com.javierortiz.buildgate.buildgate.features.buildings.domain.repository.BuildingRepository;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.valueobjects.BuildingId;
import java.util.UUID;

public class DeleteBuildingUseCase {
    private final BuildingRepository repository;

    public DeleteBuildingUseCase(BuildingRepository repository){
        this.repository = repository;
    }

    public void execute(UUID id){
        repository.deleteById(BuildingId.from(id));
    }
}