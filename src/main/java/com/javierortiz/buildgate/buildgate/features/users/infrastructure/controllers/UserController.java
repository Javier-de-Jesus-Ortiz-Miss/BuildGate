package com.javierortiz.buildgate.buildgate.features.users.infrastructure.controllers;

import com.javierortiz.buildgate.buildgate.features.users.application.dto.*;
import com.javierortiz.buildgate.buildgate.features.users.application.usecases.CreateUserUseCase;
import com.javierortiz.buildgate.buildgate.features.users.application.usecases.GetAllUsersUseCase;
import com.javierortiz.buildgate.buildgate.features.users.domain.model.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final GetAllUsersUseCase getAllUsersUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createUser(@Valid @RequestBody CreateUserRequest request) {
        createUserUseCase.execute(request);
    }

    @GetMapping
    public List<UserResponse> getUsers() {
        return getAllUsersUseCase.execute().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId().getValue(),
                user.getName().value(),
                user.getEmail().getValue(),
                user.getRole().name(),
                user.getCreatedAt()
        );
    }
}

