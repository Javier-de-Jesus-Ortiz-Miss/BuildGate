package com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("Email Value Object Tests")
class EmailTest {

    @Test
    @DisplayName("Debe crear email válido correctamente")
    void shouldCreateValidEmail() {
        // Given
        String validEmail = "user@example.com";

        // When
        Email email = new Email(validEmail);

        // Then
        assertThat(email.getValue()).isEqualTo(validEmail);
    }

    @ParameterizedTest
    @DisplayName("Debe aceptar emails válidos")
    @ValueSource(strings = {
            "user@example.com",
            "test.user@example.com",
            "user+tag@example.co.uk",
            "user_name@example-domain.com",
            "123@example.com"
    })
    void shouldAcceptValidEmails(String validEmail) {
        // When & Then
        Email email = new Email(validEmail);
        assertThat(email.getValue()).isEqualTo(validEmail);
    }

    @ParameterizedTest
    @DisplayName("Debe rechazar emails inválidos")
    @ValueSource(strings = {
            "invalid",
            "@example.com",
            "user@",
            "user @example.com"
    })
    void shouldRejectInvalidEmails(String invalidEmail) {
        // When & Then
        assertThatThrownBy(() -> new Email(invalidEmail))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid email");
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando email es null")
    void shouldThrowExceptionWhenEmailIsNull() {
        // When & Then
        assertThatThrownBy(() -> new Email(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid email");
    }

    @Test
    @DisplayName("Dos emails con el mismo valor deben ser iguales")
    void shouldBeEqualWhenSameValue() {
        // Given
        Email email1 = new Email("test@example.com");
        Email email2 = new Email("test@example.com");

        // When & Then
        assertThat(email1).isEqualTo(email2);
        assertThat(email1.hashCode()).isEqualTo(email2.hashCode());
    }

    @Test
    @DisplayName("Dos emails con diferente valor no deben ser iguales")
    void shouldNotBeEqualWhenDifferentValue() {
        // Given
        Email email1 = new Email("test1@example.com");
        Email email2 = new Email("test2@example.com");

        // When & Then
        assertThat(email1).isNotEqualTo(email2);
    }
}
