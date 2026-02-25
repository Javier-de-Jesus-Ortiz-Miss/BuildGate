package com.javierortiz.buildgate.buildgate.features.accesscode.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface JpaAccessCodeRepository extends JpaRepository<AccessCodeEntity, UUID> {

    Optional<AccessCodeEntity> findByCode(String code);
}