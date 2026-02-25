package com.javierortiz.buildgate.buildgate.features.users.application.dto;

public record CreateUserRequest(
        String name,
        String email,
        String password,
        String role
) {
}
