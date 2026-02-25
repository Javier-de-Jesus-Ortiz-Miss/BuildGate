package com.javierortiz.buildgate.buildgate.features.accesscode.application.dto;

import java.time.Instant;
import java.util.UUID;

public record AccessCodeResponse(
        UUID id,
        UUID userId,
        UUID buildingId,
        String code,
        Instant createdAt,
        Instant expiresAt,
        boolean used
) {}