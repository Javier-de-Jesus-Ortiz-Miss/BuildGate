package com.javierortiz.buildgate.buildgate.features.accesscode.application.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateAccessCodeRequest(
        @NotNull(message = "User ID is required")
        UUID userId,

        @NotNull(message = "Building ID is required")
        UUID buildingId
) {}
