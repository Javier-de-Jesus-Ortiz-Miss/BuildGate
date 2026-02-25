package com.javierortiz.buildgate.buildgate.features.users.domain.repository;

import com.javierortiz.buildgate.buildgate.features.users.domain.model.User;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.Email;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.UserId;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    List<User> findAll();
    Optional<User> findByEmail(Email email);
    Optional<User> findById(UserId userId);
    boolean existsByEmail(Email email);
    void deleteById(UserId id);
}
