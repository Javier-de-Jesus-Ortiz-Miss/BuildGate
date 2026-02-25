package com.javierortiz.buildgate.buildgate.shared.exceptions;

public class AccessCodeAlreadyUsedException extends RuntimeException {
    public AccessCodeAlreadyUsedException(String message) {
        super(message);
    }
}
