package com.javierortiz.buildgate.buildgate.features.users.application.dto;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String email,
        String role,
        Instant createdAt
) {}
