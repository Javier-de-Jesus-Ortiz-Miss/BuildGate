package com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Password Value Object Tests")
class PasswordTest {

    @Test
    @DisplayName("Debe crear contraseña válida correctamente")
    void shouldCreateValidPassword() {
        // Given
        String validPassword = "SecurePass123";

        // When
        Password password = new Password(validPassword);

        // Then
        assertThat(password.getValue()).isEqualTo(validPassword);
    }

    @ParameterizedTest
    @DisplayName("Debe aceptar contraseñas válidas")
    @ValueSource(strings = {
            "password",
            "SecurePass123",
            "$2a$10$hashedPassword",
            "Very_Long_Password_With_Special_Characters!@#$%"
    })
    void shouldAcceptValidPasswords(String validPassword) {
        // When & Then
        Password password = new Password(validPassword);
        assertThat(password.getValue()).isEqualTo(validPassword);
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando contraseña es null")
    void shouldThrowExceptionWhenPasswordIsNull() {
        // When & Then
        assertThatThrownBy(() -> new Password(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Password empty");
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando contraseña está vacía")
    void shouldThrowExceptionWhenPasswordIsEmpty() {
        // When & Then
        assertThatThrownBy(() -> new Password(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Password empty");
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando contraseña es solo espacios")
    void shouldThrowExceptionWhenPasswordIsBlank() {
        // When & Then
        assertThatThrownBy(() -> new Password("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Password empty");
    }

    @Test
    @DisplayName("Debe aceptar contraseña hasheada de BCrypt")
    void shouldAcceptBCryptHashedPassword() {
        // Given
        String bcryptHash = "$2a$10$N9qo8uLOickgx2ZMRZoMye.IcZLqjNm0.l2EqGkzCrjZzPx1f7w.u";

        // When
        Password password = new Password(bcryptHash);

        // Then
        assertThat(password.getValue()).isEqualTo(bcryptHash);
    }
}
