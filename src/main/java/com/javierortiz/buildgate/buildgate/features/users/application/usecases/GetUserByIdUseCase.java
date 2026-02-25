package com.javierortiz.buildgate.buildgate.features.users.application.usecases;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.UserId;
import com.javierortiz.buildgate.buildgate.features.users.domain.model.User;
import java.util.UUID;

public class GetUserByIdUseCase {
    private final UserRepository repository;

    public GetUserByIdUseCase(UserRepository repository){
        this.repository = repository;
    }

    public User execute(UUID id){
        return repository.findById(UserId.from(id)).orElseThrow();
    }
}