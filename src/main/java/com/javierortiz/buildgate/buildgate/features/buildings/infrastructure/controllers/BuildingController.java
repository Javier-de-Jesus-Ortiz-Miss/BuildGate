package com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.controllers;

import com.javierortiz.buildgate.buildgate.features.buildings.application.dto.*;
import com.javierortiz.buildgate.buildgate.features.buildings.application.usecases.*;
import com.javierortiz.buildgate.buildgate.features.buildings.domain.model.Building;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/buildings")
@RequiredArgsConstructor
public class BuildingController {

    private final CreateBuildingUseCase createUseCase;
    private final GetAllBuildingsUseCase getAllUseCase;
    private final DeleteBuildingUseCase deleteUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@Valid @RequestBody CreateBuildingRequest request){
        createUseCase.execute(request);
    }

    @GetMapping
    public List<BuildingResponse> getAll(){
        return getAllUseCase.execute().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id){
        deleteUseCase.execute(id);
    }

    private BuildingResponse toResponse(Building b){
        return new BuildingResponse(
                b.getId().getValue(),
                b.getName().value(),
                b.getLocation(),
                b.getCreatedAt()
        );
    }
}