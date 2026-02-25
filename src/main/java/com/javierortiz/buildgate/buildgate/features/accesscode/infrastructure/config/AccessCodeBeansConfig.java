package com.javierortiz.buildgate.buildgate.features.accesscode.infrastructure.config;

import com.javierortiz.buildgate.buildgate.features.accesscode.application.usecases.*;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.repository.AccessCodeRepository;
import com.javierortiz.buildgate.buildgate.features.accesscode.infrastructure.persistence.AccessCodeRepositoryImpl;
import com.javierortiz.buildgate.buildgate.features.accesscode.infrastructure.persistence.JpaAccessCodeRepository;
import com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.persistence.JpaBuildingRepository;
import com.javierortiz.buildgate.buildgate.features.users.infrastructure.persistence.JpaUserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AccessCodeBeansConfig {

    @Bean
    public AccessCodeRepository accessCodeRepository(
            JpaAccessCodeRepository jpa,
            JpaUserRepository userRepository,
            JpaBuildingRepository buildingRepository
    ) {
        return new AccessCodeRepositoryImpl(jpa, userRepository, buildingRepository);
    }

    @Bean
    public CreateAccessCodeUseCase createAccessCodeUseCase(AccessCodeRepository repository) {
        return new CreateAccessCodeUseCase(repository);
    }

    @Bean
    public GetAccessCodeUseCase getAccessCodeUseCase(AccessCodeRepository repository) {
        return new GetAccessCodeUseCase(repository);
    }

    @Bean
    public VerifyAccessCodeUseCase verifyAccessCodeUseCase(AccessCodeRepository repository) {
        return new VerifyAccessCodeUseCase(repository);
    }
}

