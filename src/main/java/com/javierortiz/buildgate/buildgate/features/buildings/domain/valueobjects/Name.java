package com.javierortiz.buildgate.buildgate.features.buildings.domain.valueobjects;

public record Name(String value){
    public Name {
        if(value == null || value.isBlank()){
            throw new IllegalArgumentException("Building name cannot be null or blank");
        }
        if(value.length() < 2 || value.length() > 100){
            throw new IllegalArgumentException("Building name must be between 2 and 100 characters");
        }
    }
}