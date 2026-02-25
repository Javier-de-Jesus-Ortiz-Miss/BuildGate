package com.javierortiz.buildgate.buildgate.shared.exceptions;

public class AccessCodeExpiredException extends RuntimeException {
    public AccessCodeExpiredException(String message) {
        super(message);
    }
}
