package com.javierortiz.buildgate.buildgate.features.auth.application.usecases;

import com.javierortiz.buildgate.buildgate.features.auth.application.dto.*;
import com.javierortiz.buildgate.buildgate.features.auth.domain.model.AuthUser;
import com.javierortiz.buildgate.buildgate.features.auth.domain.ports.*;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.Email;
import com.javierortiz.buildgate.buildgate.shared.exceptions.InvalidCredentialsException;

public class LoginUseCase {

    private final UserRepository userRepository;
    private final PasswordVerifier passwordVerifier;
    private final TokenGenerator tokenGenerator;

    public LoginUseCase(
            UserRepository userRepository,
            PasswordVerifier passwordVerifier,
            TokenGenerator tokenGenerator
    ) {
        this.userRepository = userRepository;
        this.passwordVerifier = passwordVerifier;
        this.tokenGenerator = tokenGenerator;
    }

    public AuthResponse execute(LoginRequest request){
        var user = userRepository
                .findByEmail(new Email(request.email()))
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        if(!passwordVerifier.matches(
                request.password(),
                user.getPassword().getValue()
        )){
            throw new InvalidCredentialsException("Invalid email or password");
        }

        AuthUser authUser = new AuthUser(
                user.getId().getValue(),
                user.getEmail().getValue(),
                user.getPassword().getValue(),
                user.getRole().name()
        );

        String token = tokenGenerator.generate(authUser);
        return new AuthResponse(token);
    }
}

