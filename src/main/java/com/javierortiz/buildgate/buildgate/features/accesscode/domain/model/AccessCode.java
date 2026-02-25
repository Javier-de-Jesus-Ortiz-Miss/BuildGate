package com.javierortiz.buildgate.buildgate.features.accesscode.domain.model;

import com.javierortiz.buildgate.buildgate.features.accesscode.domain.valueobjects.*;
import java.time.Instant;
import java.util.UUID;

public class AccessCode {

    private final AccessCodeId id;
    private final UUID userId;
    private final UUID buildingId;
    private final QRCodeValue code;
    private final Instant createdAt;
    private final Instant expiresAt;
    private boolean used;

    private AccessCode(AccessCodeId id, UUID userId, UUID buildingId, QRCodeValue code,
                       Instant createdAt, Instant expiresAt, boolean used) {
        this.id = id;
        this.userId = userId;
        this.buildingId = buildingId;
        this.code = code;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.used = used;
    }

    public static AccessCode create(UUID userId, UUID buildingId, Instant createdAt, Instant expiresAt) {
        return new AccessCode(
                AccessCodeId.generate(),
                userId,
                buildingId,
                QRCodeValue.generate(),
                createdAt,
                expiresAt,
                false
        );
    }

    public static AccessCode restore(AccessCodeId id, UUID userId, UUID buildingId,
                                     QRCodeValue code, Instant createdAt, Instant expiresAt, boolean used) {
        return new AccessCode(id, userId, buildingId, code, createdAt, expiresAt, used);
    }

    public AccessCodeId getId() { return id; }
    public UUID getUserId() { return userId; }
    public UUID getBuildingId() { return buildingId; }
    public QRCodeValue getCode() { return code; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getExpiresAt() { return expiresAt; }
    public boolean isUsed() { return used; }

    public void markAsUsed() { this.used = true; }
}