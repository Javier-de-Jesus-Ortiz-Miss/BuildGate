package com.javierortiz.buildgate.buildgate.features.accesscode.application.usecases;

import com.javierortiz.buildgate.buildgate.features.accesscode.application.dto.CreateAccessCodeRequest;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.model.AccessCode;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.repository.AccessCodeRepository;

import java.time.Instant;

public class CreateAccessCodeUseCase {
    private final AccessCodeRepository repository;

    public CreateAccessCodeUseCase(AccessCodeRepository repository) {
        this.repository = repository;
    }

    public AccessCode execute(CreateAccessCodeRequest request) {
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(300);

        AccessCode code = AccessCode.create(
                request.userId(),
                request.buildingId(),
                now,
                expiresAt
        );

        return repository.save(code);
    }
}