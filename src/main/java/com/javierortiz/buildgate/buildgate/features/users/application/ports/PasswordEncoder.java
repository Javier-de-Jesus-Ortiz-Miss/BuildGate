package com.javierortiz.buildgate.buildgate.features.users.application.ports;

public interface PasswordEncoder {
    String encode(String rawPassword);
}