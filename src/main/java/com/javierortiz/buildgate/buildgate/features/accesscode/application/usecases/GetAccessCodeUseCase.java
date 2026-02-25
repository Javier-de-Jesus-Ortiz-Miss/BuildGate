package com.javierortiz.buildgate.buildgate.features.accesscode.application.usecases;

import com.javierortiz.buildgate.buildgate.features.accesscode.domain.model.AccessCode;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.repository.AccessCodeRepository;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.valueobjects.QRCodeValue;

import java.util.Optional;

public class GetAccessCodeUseCase {
    private final AccessCodeRepository repository;

    public GetAccessCodeUseCase(AccessCodeRepository repository) {
        this.repository = repository;
    }

    public Optional<AccessCode> execute(String qrCode) {
        return repository.findByCode(new QRCodeValue(qrCode));
    }
}