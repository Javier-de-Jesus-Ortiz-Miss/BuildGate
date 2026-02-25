package com.javierortiz.buildgate.buildgate.features.auth.domain.ports;

import com.javierortiz.buildgate.buildgate.features.auth.domain.model.AuthUser;

public interface TokenGenerator {
    String generate(AuthUser user);
}