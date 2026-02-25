package com.javierortiz.buildgate.buildgate.features.buildings.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateBuildingRequest(
        @NotBlank(message = "Building name is required")
        @Size(min = 2, max = 100, message = "Building name must be between 2 and 100 characters")
        String name,

        @NotBlank(message = "Location is required")
        @Size(min = 5, max = 200, message = "Location must be between 5 and 200 characters")
        String location
) {}

