package com.javierortiz.buildgate.buildgate.features.accesscode.domain.repository;

import com.javierortiz.buildgate.buildgate.features.accesscode.domain.model.AccessCode;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.valueobjects.QRCodeValue;

import java.util.List;
import java.util.Optional;

public interface AccessCodeRepository {

    AccessCode save(AccessCode code);
    Optional<AccessCode> findByCode(QRCodeValue code);
    List<AccessCode> findAll();
}