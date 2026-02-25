package com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects;

public class Password {

    private final String value;

    public Password(String value){
        if(value == null || value.isBlank()){
            throw new IllegalArgumentException("Password empty");
        }
        this.value = value;
    }

    public String getValue(){
        return value;
    }
}