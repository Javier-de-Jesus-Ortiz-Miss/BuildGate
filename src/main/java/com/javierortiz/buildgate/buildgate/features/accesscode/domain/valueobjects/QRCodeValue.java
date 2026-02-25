package com.javierortiz.buildgate.buildgate.features.accesscode.domain.valueobjects;

import java.util.UUID;

public class QRCodeValue {

    private final String value;

    public QRCodeValue(String value) {
        if(value == null || value.isBlank()) {
            throw new IllegalArgumentException("QR code cannot be null or blank");
        }
        this.value = value;
    }

    public static QRCodeValue generate() {
        return new QRCodeValue(UUID.randomUUID().toString());
    }

    public String getValue() { return value; }
}

