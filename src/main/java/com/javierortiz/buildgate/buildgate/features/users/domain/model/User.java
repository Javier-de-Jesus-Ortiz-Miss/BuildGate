package com.javierortiz.buildgate.buildgate.features.users.domain.model;

import com.javierortiz.buildgate.buildgate.features.users.domain.enums.Role;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.Email;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.Name;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.Password;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.UserId;
import java.time.Instant;

public class User {
    private final UserId id;
    private final Name name;
    private final Email email;
    private final Password password;
    private final Role role;
    private final Instant createdAt;

    private User(UserId id, Name name, Email email, Password password, Role role, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.createdAt = createdAt;
    }

    public static User create(Name name, Email email, Password password, Role role) {
        return new User(UserId.generate(), name, email, password, role, Instant.now());
    }

    public static User restore(UserId id, Name name, Email email, Password password, Role role, Instant createdAt) {
        return new User(id, name, email, password, role, createdAt);
    }

    public UserId getId() {
        return id;
    }

    public Name getName() {
        return name;
    }

    public Email getEmail() {
        return email;
    }

    public Password getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }




}
