package com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects;

public record Name(String value){
    public Name {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if (value.length() < 2 || value.length() > 50) {
            throw new IllegalArgumentException("Name must be between 2 and 50 characters");
        }
    }
}
