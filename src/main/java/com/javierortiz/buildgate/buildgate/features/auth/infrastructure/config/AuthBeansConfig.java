package com.javierortiz.buildgate.buildgate.features.auth.infrastructure.config;

import com.javierortiz.buildgate.buildgate.features.auth.application.usecases.LoginUseCase;
import com.javierortiz.buildgate.buildgate.features.auth.domain.ports.*;
import com.javierortiz.buildgate.buildgate.features.auth.infrastructure.jwt.JwtTokenGenerator;
import com.javierortiz.buildgate.buildgate.features.auth.infrastructure.security.BCryptPasswordVerifier;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AuthBeansConfig {

    @Bean
    public TokenGenerator tokenGenerator(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expirationTime
    ){
        return new JwtTokenGenerator(secret, expirationTime);
    }

    @Bean
    public PasswordVerifier passwordVerifier(){
        return new BCryptPasswordVerifier();
    }

    @Bean
    public LoginUseCase loginUseCase(
            UserRepository repository,
            PasswordVerifier verifier,
            TokenGenerator generator
    ){
        return new LoginUseCase(repository, verifier, generator);
    }
}

