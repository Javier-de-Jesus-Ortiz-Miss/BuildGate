package com.javierortiz.buildgate.buildgate.features.accesscode.infrastructure.persistence;

import com.javierortiz.buildgate.buildgate.features.buildings.infrastructure.persistence.BuildingEntity;
import com.javierortiz.buildgate.buildgate.features.users.infrastructure.persistence.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "access_codes", indexes = {
    @Index(name = "idx_access_code", columnList = "code"),
    @Index(name = "idx_user_id", columnList = "user_id"),
    @Index(name = "idx_building_id", columnList = "building_id")
})
@Getter
@Setter
@NoArgsConstructor
public class AccessCodeEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id", nullable = false)
    private BuildingEntity building;

    @Column(nullable = false, unique = true, length = 100)
    private String code;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant expiresAt;

    @Column(nullable = false)
    private boolean used;
}

