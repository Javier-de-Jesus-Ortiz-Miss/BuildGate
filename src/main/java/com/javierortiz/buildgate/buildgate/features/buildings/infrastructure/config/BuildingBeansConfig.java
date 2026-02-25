package com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.config;

import com.javierortiz.buildgate.buildgate.features.buildings.application.usecases.*;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.repository.BuildingRepository;
import com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.persistence.BuildingRepositoryImpl;
import com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.persistence.JpaBuildingRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BuildingBeansConfig {

    @Bean
    public BuildingRepository buildingRepository(JpaBuildingRepository jpa){
        return new BuildingRepositoryImpl(jpa);
    }

    @Bean
    public CreateBuildingUseCase createBuildingUseCase(BuildingRepository repository){
        return new CreateBuildingUseCase(repository);
    }

    @Bean
    public GetAllBuildingsUseCase getAllBuildingsUseCase(BuildingRepository repository){
        return new GetAllBuildingsUseCase(repository);
    }

    @Bean
    public DeleteBuildingUseCase deleteBuildingUseCase(BuildingRepository repository){
        return new DeleteBuildingUseCase(repository);
    }
}