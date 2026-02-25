package com.javierortiz.buildgate.buildgate.features.users.infrastructure.security;

import com.javierortiz.buildgate.buildgate.features.users.application.ports.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCryptPasswordEncoderAdapter implements PasswordEncoder {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public String encode(String raw){
        return encoder.encode(raw);
    }
}