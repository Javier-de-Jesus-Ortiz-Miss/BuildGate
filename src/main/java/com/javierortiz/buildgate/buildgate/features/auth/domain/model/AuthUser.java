package com.javierortiz.buildgate.buildgate.features.auth.domain.model;

import java.util.UUID;

public record AuthUser(
        UUID id,
        String email,
        String password,
        String role
) {}