package com.javierortiz.buildgate.buildgate.features.users.application.usecases;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.UserId;
import java.util.UUID;

public class DeleteUserUseCase {
    private final UserRepository repository;

    public DeleteUserUseCase(UserRepository repository){
        this.repository = repository;
    }

    public void execute(UUID id){
        repository.deleteById(UserId.from(id));
    }
}