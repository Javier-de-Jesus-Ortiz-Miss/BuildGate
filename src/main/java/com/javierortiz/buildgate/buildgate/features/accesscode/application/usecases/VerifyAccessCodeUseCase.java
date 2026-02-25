package com.javierortiz.buildgate.buildgate.features.accesscode.application.usecases;

import com.javierortiz.buildgate.buildgate.features.accesscode.domain.model.AccessCode;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.repository.AccessCodeRepository;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.valueobjects.QRCodeValue;
import com.javierortiz.buildgate.buildgate.shared.exceptions.AccessCodeAlreadyUsedException;
import com.javierortiz.buildgate.buildgate.shared.exceptions.AccessCodeExpiredException;
import com.javierortiz.buildgate.buildgate.shared.exceptions.AccessCodeNotFoundException;

import java.time.Instant;

public class VerifyAccessCodeUseCase {
    private final AccessCodeRepository repository;

    public VerifyAccessCodeUseCase(AccessCodeRepository repository) {
        this.repository = repository;
    }

    public AccessCode execute(String qrCode) {
        AccessCode code = repository.findByCode(new QRCodeValue(qrCode))
                .orElseThrow(() -> new AccessCodeNotFoundException("Access code not found"));

        if (code.isUsed()) {
            throw new AccessCodeAlreadyUsedException("Access code has already been used");
        }

        if (Instant.now().isAfter(code.getExpiresAt())) {
            throw new AccessCodeExpiredException("Access code has expired");
        }

        code.markAsUsed();
        repository.save(code);

        return code;
    }
}

