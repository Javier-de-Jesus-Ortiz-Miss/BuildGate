package com.javierortiz.buildgate.buildgate.features.users.application.dto;

public record UpdateUserRequest(
        String name,
        String email
) {}
