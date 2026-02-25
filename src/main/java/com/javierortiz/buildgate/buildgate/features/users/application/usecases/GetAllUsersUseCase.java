package com.javierortiz.buildgate.buildgate.features.users.application.usecases;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import com.javierortiz.buildgate.buildgate.features.users.domain.model.User;

import java.util.List;

public class GetAllUsersUseCase {
    private final UserRepository repository;

    public GetAllUsersUseCase(UserRepository repository){
        this.repository = repository;
    }

    public List<User> execute(){
        return repository.findAll();
    }
}
