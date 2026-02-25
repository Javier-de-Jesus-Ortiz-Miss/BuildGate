package com.javierortiz.buildgate.buildgate.features.users.infrastructure.persistence;

import com.javierortiz.buildgate.buildgate.features.users.domain.model.User;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.*;
import com.javierortiz.buildgate.buildgate.features.users.domain.enums.Role;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserRepositoryImpl implements UserRepository {
    private final JpaUserRepository jpa;

    public UserRepositoryImpl(JpaUserRepository jpa){
        this.jpa = jpa;
    }

    @Override
    public User save(User user){
        UserEntity entity = new UserEntity();

        entity.setId(user.getId().getValue());
        entity.setName(user.getName().value());
        entity.setEmail(user.getEmail().getValue());
        entity.setPassword(user.getPassword().getValue());
        entity.setRole(user.getRole().name());
        entity.setCreatedAt(user.getCreatedAt());

        jpa.save(entity);

        return user;
    }

    @Override
    public List<User> findAll(){
        return jpa.findAll().stream()
                .map(this::map)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<User> findById(UserId id){
        return jpa.findById(id.getValue()).map(this::map);
    }

    @Override
    public Optional<User> findByEmail(Email email){
        return jpa.findByEmail(email.getValue()).map(this::map);
    }

    @Override
    public boolean existsByEmail(Email email){
        return jpa.existsByEmail(email.getValue());
    }

    @Override
    public void deleteById(UserId id){
        jpa.deleteById(id.getValue());
    }

    private User map(UserEntity e){
        return User.restore(
                UserId.from(e.getId()),
                new Name(e.getName()),
                new Email(e.getEmail()),
                new Password(e.getPassword()),
                Role.valueOf(e.getRole()),
                e.getCreatedAt()
        );
    }
}