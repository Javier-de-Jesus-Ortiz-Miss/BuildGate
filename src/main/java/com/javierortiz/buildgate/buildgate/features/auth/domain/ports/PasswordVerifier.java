package com.javierortiz.buildgate.buildgate.features.auth.domain.ports;

public interface PasswordVerifier {
    boolean matches(String rawPassword, String hashedPassword);
}