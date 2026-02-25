package com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects;

import java.util.UUID;

public class UserId {
    private final UUID value;

    private UserId(UUID value) {
        this.value = value;
    }
    public static UserId generate() {
        return new UserId(UUID.randomUUID());
    }

    public static UserId from(UUID uuid) {
        return new UserId(uuid);
    }

    public UUID getValue() {
        return value;
    }

}
