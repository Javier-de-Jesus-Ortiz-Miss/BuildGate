package com.javierortiz.buildgate.buildgate.features.accesscode.infrastructure.persistence;

import com.javierortiz.buildgate.buildgate.features.accesscode.domain.model.AccessCode;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.repository.AccessCodeRepository;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.valueobjects.AccessCodeId;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.valueobjects.QRCodeValue;
import com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.persistence.BuildingEntity;
import com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.persistence.JpaBuildingRepository;
import com.javierortiz.buildgate.buildgate.features.users.infrastructure.persistence.JpaUserRepository;
import com.javierortiz.buildgate.buildgate.features.users.infrastructure.persistence.UserEntity;
import com.javierortiz.buildgate.buildgate.shared.exceptions.BuildingNotFoundException;
import com.javierortiz.buildgate.buildgate.shared.exceptions.UserNotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AccessCodeRepositoryImpl implements AccessCodeRepository {

    private final JpaAccessCodeRepository jpa;
    private final JpaUserRepository userRepository;
    private final JpaBuildingRepository buildingRepository;

    public AccessCodeRepositoryImpl(
            JpaAccessCodeRepository jpa,
            JpaUserRepository userRepository,
            JpaBuildingRepository buildingRepository
    ) {
        this.jpa = jpa;
        this.userRepository = userRepository;
        this.buildingRepository = buildingRepository;
    }

    @Override
    public AccessCode save(AccessCode code) {
        UserEntity user = userRepository.findById(code.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found: " + code.getUserId()));

        BuildingEntity building = buildingRepository.findById(code.getBuildingId())
                .orElseThrow(() -> new BuildingNotFoundException("Building not found: " + code.getBuildingId()));

        AccessCodeEntity entity = new AccessCodeEntity();
        entity.setId(code.getId().getValue());
        entity.setUser(user);
        entity.setBuilding(building);
        entity.setCode(code.getCode().getValue());
        entity.setCreatedAt(code.getCreatedAt());
        entity.setExpiresAt(code.getExpiresAt());
        entity.setUsed(code.isUsed());

        jpa.save(entity);
        return code;
    }

    @Override
    public Optional<AccessCode> findByCode(QRCodeValue code) {
        return jpa.findByCode(code.getValue()).map(this::map);
    }

    @Override
    public List<AccessCode> findAll() {
        return jpa.findAll().stream().map(this::map).collect(Collectors.toList());
    }

    private AccessCode map(AccessCodeEntity e) {
        return AccessCode.restore(
                AccessCodeId.from(e.getId()),
                e.getUser().getId(),
                e.getBuilding().getId(),
                new QRCodeValue(e.getCode()),
                e.getCreatedAt(),
                e.getExpiresAt(),
                e.isUsed()
        );
    }
}


