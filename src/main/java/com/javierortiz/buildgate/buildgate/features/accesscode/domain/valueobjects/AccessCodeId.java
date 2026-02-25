package com.javierortiz.buildgate.buildgate.features.accesscode.domain.valueobjects;

import java.util.UUID;

public class AccessCodeId {

    private final UUID value;

    private AccessCodeId(UUID value) { this.value = value; }

    public static AccessCodeId generate() { return new AccessCodeId(UUID.randomUUID()); }

    public static AccessCodeId from(UUID value) { return new AccessCodeId(value); }

    public UUID getValue() { return value; }
}

