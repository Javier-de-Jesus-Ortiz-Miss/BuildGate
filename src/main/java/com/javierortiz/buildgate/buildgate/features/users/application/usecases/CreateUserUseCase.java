package com.javierortiz.buildgate.buildgate.features.users.application.usecases;

import com.javierortiz.buildgate.buildgate.features.users.application.dto.CreateUserRequest;
import com.javierortiz.buildgate.buildgate.features.users.application.ports.PasswordEncoder;
import com.javierortiz.buildgate.buildgate.features.users.domain.enums.Role;
import com.javierortiz.buildgate.buildgate.features.users.domain.model.User;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.*;
import com.javierortiz.buildgate.buildgate.shared.exceptions.EmailAlreadyExistsException;

public class CreateUserUseCase {
    private final UserRepository repository;
    private final PasswordEncoder encoder;

    public CreateUserUseCase(UserRepository repository, PasswordEncoder encoder){
        this.repository = repository;
        this.encoder = encoder;
    }

    public void execute(CreateUserRequest request){
        Email email = new Email(request.email());
        if(repository.existsByEmail(email)){
            throw new EmailAlreadyExistsException("Email already registered: " + request.email());
        }
        String hashed = encoder.encode(request.password());
        User user = User.create(
                new Name(request.name()),
                email,
                new Password(hashed),
                Role.valueOf(request.role().toUpperCase())
        );
        repository.save(user);
    }
}

