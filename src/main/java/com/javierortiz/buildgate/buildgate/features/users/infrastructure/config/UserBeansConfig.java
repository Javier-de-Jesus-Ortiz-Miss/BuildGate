package com.javierortiz.buildgate.buildgate.features.users.infrastructure.config;

import com.javierortiz.buildgate.buildgate.features.users.application.ports.PasswordEncoder;
import com.javierortiz.buildgate.buildgate.features.users.application.usecases.*;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import com.javierortiz.buildgate.buildgate.features.users.infrastructure.persistence.JpaUserRepository;
import com.javierortiz.buildgate.buildgate.features.users.infrastructure.persistence.UserRepositoryImpl;
import com.javierortiz.buildgate.buildgate.features.users.infrastructure.security.BCryptPasswordEncoderAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserBeansConfig {

    @Bean
    public UserRepository userRepository(JpaUserRepository jpaUserRepository) {
        return new UserRepositoryImpl(jpaUserRepository);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoderAdapter();
    }

    @Bean
    public CreateUserUseCase createUserUseCase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return new CreateUserUseCase(userRepository, passwordEncoder);
    }

    @Bean
    public GetAllUsersUseCase getAllUsersUseCase(UserRepository userRepository) {
        return new GetAllUsersUseCase(userRepository);
    }

    @Bean
    public GetUserByIdUseCase getUserByIdUseCase(UserRepository userRepository) {
        return new GetUserByIdUseCase(userRepository);
    }

    @Bean
    public DeleteUserUseCase deleteUserUseCase(UserRepository userRepository) {
        return new DeleteUserUseCase(userRepository);
    }
}
