package com.javierortiz.buildgate.buildgate.features.auth.infrastructure.security;

import com.javierortiz.buildgate.buildgate.features.auth.domain.ports.PasswordVerifier;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCryptPasswordVerifier implements PasswordVerifier {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public boolean matches(String rawPassword, String hashedPassword) {
        return encoder.matches(rawPassword, hashedPassword);
    }
}