package com.javierortiz.buildgate.buildgate.features.auth.infrastructure.jwt;

import com.javierortiz.buildgate.buildgate.features.auth.domain.model.AuthUser;
import com.javierortiz.buildgate.buildgate.features.auth.domain.ports.TokenGenerator;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.SignatureAlgorithm;

import java.security.Key;
import java.util.Date;

public class JwtTokenGenerator implements TokenGenerator {

    private final Key key;
    private final long expirationTime;

    public JwtTokenGenerator(String secret, long expirationTime) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.expirationTime = expirationTime;
    }

    @Override
    public String generate(AuthUser user) {
        return Jwts.builder()
                .setSubject(user.email())
                .claim("role", user.role())
                .claim("userId", user.id())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
}

