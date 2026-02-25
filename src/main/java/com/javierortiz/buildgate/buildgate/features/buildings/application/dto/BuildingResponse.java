package com.javierortiz.buildgate.buildgate.features.buildings.application.dto;

import java.time.Instant;
import java.util.UUID;

public record BuildingResponse(
        UUID id,
        String name,
        String location,
        Instant createdAt
) {}