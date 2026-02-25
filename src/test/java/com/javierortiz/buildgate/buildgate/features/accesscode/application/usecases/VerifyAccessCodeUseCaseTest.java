package com.javierortiz.buildgate.buildgate.features.accesscode.application.usecases;

import com.javierortiz.buildgate.buildgate.features.accesscode.domain.model.AccessCode;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.repository.AccessCodeRepository;
import com.javierortiz.buildgate.buildgate.features.accesscode.domain.valueobjects.QRCodeValue;
import com.javierortiz.buildgate.buildgate.shared.exceptions.AccessCodeAlreadyUsedException;
import com.javierortiz.buildgate.buildgate.shared.exceptions.AccessCodeExpiredException;
import com.javierortiz.buildgate.buildgate.shared.exceptions.AccessCodeNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("VerifyAccessCodeUseCase Tests")
class VerifyAccessCodeUseCaseTest {

    @Mock
    private AccessCodeRepository accessCodeRepository;

    private VerifyAccessCodeUseCase verifyAccessCodeUseCase;

    @BeforeEach
    void setUp() {
        verifyAccessCodeUseCase = new VerifyAccessCodeUseCase(accessCodeRepository);
    }

    @Test
    @DisplayName("Debe verificar código exitosamente cuando es válido")
    void shouldVerifyCodeSuccessfully() {
        // Given
        String qrCode = "valid-qr-code-123";
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(300); // 5 minutos en el futuro

        AccessCode accessCode = AccessCode.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                now,
                expiresAt
        );

        when(accessCodeRepository.findByCode(any(QRCodeValue.class)))
                .thenReturn(Optional.of(accessCode));
        when(accessCodeRepository.save(any(AccessCode.class)))
                .thenReturn(accessCode);

        // When
        AccessCode result = verifyAccessCodeUseCase.execute(qrCode);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.isUsed()).isTrue();

        verify(accessCodeRepository).findByCode(any(QRCodeValue.class));
        verify(accessCodeRepository).save(any(AccessCode.class));
    }

    @Test
    @DisplayName("Debe lanzar AccessCodeNotFoundException cuando el código no existe")
    void shouldThrowAccessCodeNotFoundWhenCodeDoesNotExist() {
        // Given
        String qrCode = "non-existent-code";

        when(accessCodeRepository.findByCode(any(QRCodeValue.class)))
                .thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> verifyAccessCodeUseCase.execute(qrCode))
                .isInstanceOf(AccessCodeNotFoundException.class)
                .hasMessageContaining("Access code not found");

        verify(accessCodeRepository).findByCode(any(QRCodeValue.class));
        verify(accessCodeRepository, never()).save(any(AccessCode.class));
    }

    @Test
    @DisplayName("Debe lanzar AccessCodeAlreadyUsedException cuando el código ya fue usado")
    void shouldThrowAccessCodeAlreadyUsedWhenCodeIsUsed() {
        // Given
        String qrCode = "used-code-123";
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(300);

        AccessCode accessCode = AccessCode.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                now,
                expiresAt
        );
        accessCode.markAsUsed(); // Marcar como usado

        when(accessCodeRepository.findByCode(any(QRCodeValue.class)))
                .thenReturn(Optional.of(accessCode));

        // When & Then
        assertThatThrownBy(() -> verifyAccessCodeUseCase.execute(qrCode))
                .isInstanceOf(AccessCodeAlreadyUsedException.class)
                .hasMessageContaining("Access code has already been used");

        verify(accessCodeRepository).findByCode(any(QRCodeValue.class));
        verify(accessCodeRepository, never()).save(any(AccessCode.class));
    }

    @Test
    @DisplayName("Debe lanzar AccessCodeExpiredException cuando el código ha expirado")
    void shouldThrowAccessCodeExpiredWhenCodeIsExpired() {
        // Given
        String qrCode = "expired-code-123";
        Instant pastTime = Instant.now().minusSeconds(600); // 10 minutos atrás
        Instant expiredAt = pastTime.plusSeconds(300); // Expiró hace 5 minutos

        AccessCode accessCode = AccessCode.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                pastTime,
                expiredAt
        );

        when(accessCodeRepository.findByCode(any(QRCodeValue.class)))
                .thenReturn(Optional.of(accessCode));

        // When & Then
        assertThatThrownBy(() -> verifyAccessCodeUseCase.execute(qrCode))
                .isInstanceOf(AccessCodeExpiredException.class)
                .hasMessageContaining("Access code has expired");

        verify(accessCodeRepository).findByCode(any(QRCodeValue.class));
        verify(accessCodeRepository, never()).save(any(AccessCode.class));
    }

    @Test
    @DisplayName("Debe marcar el código como usado después de verificación exitosa")
    void shouldMarkCodeAsUsedAfterSuccessfulVerification() {
        // Given
        String qrCode = "valid-code-456";
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(300);

        AccessCode accessCode = AccessCode.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                now,
                expiresAt
        );

        when(accessCodeRepository.findByCode(any(QRCodeValue.class)))
                .thenReturn(Optional.of(accessCode));
        when(accessCodeRepository.save(any(AccessCode.class)))
                .thenReturn(accessCode);

        // When
        verifyAccessCodeUseCase.execute(qrCode);

        // Then
        ArgumentCaptor<AccessCode> codeCaptor = ArgumentCaptor.forClass(AccessCode.class);
        verify(accessCodeRepository).save(codeCaptor.capture());

        AccessCode savedCode = codeCaptor.getValue();
        assertThat(savedCode.isUsed()).isTrue();
    }

    @Test
    @DisplayName("Debe verificar código justo antes de expirar")
    void shouldVerifyCodeJustBeforeExpiry() {
        // Given
        String qrCode = "almost-expired-code";
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(1); // Expira en 1 segundo

        AccessCode accessCode = AccessCode.create(
                UUID.randomUUID(),
                UUID.randomUUID(),
                now.minusSeconds(299),
                expiresAt
        );

        when(accessCodeRepository.findByCode(any(QRCodeValue.class)))
                .thenReturn(Optional.of(accessCode));
        when(accessCodeRepository.save(any(AccessCode.class)))
                .thenReturn(accessCode);

        // When
        AccessCode result = verifyAccessCodeUseCase.execute(qrCode);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.isUsed()).isTrue();

        verify(accessCodeRepository).findByCode(any(QRCodeValue.class));
        verify(accessCodeRepository).save(any(AccessCode.class));
    }
}
