package com.javierortiz.buildgate.buildgate.features.auth.application.usecases;

import com.javierortiz.buildgate.buildgate.features.auth.application.dto.AuthResponse;
import com.javierortiz.buildgate.buildgate.features.auth.application.dto.LoginRequest;
import com.javierortiz.buildgate.buildgate.features.auth.domain.model.AuthUser;
import com.javierortiz.buildgate.buildgate.features.auth.domain.ports.PasswordVerifier;
import com.javierortiz.buildgate.buildgate.features.auth.domain.ports.TokenGenerator;
import com.javierortiz.buildgate.buildgate.features.users.domain.enums.Role;
import com.javierortiz.buildgate.buildgate.features.users.domain.model.User;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.Email;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.Name;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.Password;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.UserId;
import com.javierortiz.buildgate.buildgate.shared.exceptions.InvalidCredentialsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("LoginUseCase Tests")
class LoginUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordVerifier passwordVerifier;

    @Mock
    private TokenGenerator tokenGenerator;

    private LoginUseCase loginUseCase;

    @BeforeEach
    void setUp() {
        loginUseCase = new LoginUseCase(userRepository, passwordVerifier, tokenGenerator);
    }

    @Test
    @DisplayName("Debe hacer login exitosamente con credenciales válidas")
    void shouldLoginSuccessfully() {
        // Given
        LoginRequest request = new LoginRequest("juan@example.com", "SecurePass123");

        User user = User.restore(
                UserId.generate(),
                new Name("Juan Pérez"),
                new Email("juan@example.com"),
                new Password("$2a$10$hashedPassword"),
                Role.CLIENT,
                Instant.now()
        );

        when(userRepository.findByEmail(any(Email.class))).thenReturn(Optional.of(user));
        when(passwordVerifier.matches("SecurePass123", "$2a$10$hashedPassword")).thenReturn(true);
        when(tokenGenerator.generate(any(AuthUser.class))).thenReturn("jwt.token.here");

        // When
        AuthResponse response = loginUseCase.execute(request);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.token()).isEqualTo("jwt.token.here");

        verify(userRepository).findByEmail(any(Email.class));
        verify(passwordVerifier).matches("SecurePass123", "$2a$10$hashedPassword");
        verify(tokenGenerator).generate(any(AuthUser.class));
    }

    @Test
    @DisplayName("Debe lanzar InvalidCredentialsException cuando el usuario no existe")
    void shouldThrowInvalidCredentialsWhenUserNotFound() {
        // Given
        LoginRequest request = new LoginRequest("noexiste@example.com", "password");

        when(userRepository.findByEmail(any(Email.class))).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> loginUseCase.execute(request))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessageContaining("Invalid email or password");

        verify(userRepository).findByEmail(any(Email.class));
        verify(passwordVerifier, never()).matches(anyString(), anyString());
        verify(tokenGenerator, never()).generate(any(AuthUser.class));
    }

    @Test
    @DisplayName("Debe lanzar InvalidCredentialsException cuando la contraseña es incorrecta")
    void shouldThrowInvalidCredentialsWhenPasswordIsWrong() {
        // Given
        LoginRequest request = new LoginRequest("juan@example.com", "WrongPassword");

        User user = User.restore(
                UserId.generate(),
                new Name("Juan Pérez"),
                new Email("juan@example.com"),
                new Password("$2a$10$hashedPassword"),
                Role.CLIENT,
                Instant.now()
        );

        when(userRepository.findByEmail(any(Email.class))).thenReturn(Optional.of(user));
        when(passwordVerifier.matches("WrongPassword", "$2a$10$hashedPassword")).thenReturn(false);

        // When & Then
        assertThatThrownBy(() -> loginUseCase.execute(request))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessageContaining("Invalid email or password");

        verify(userRepository).findByEmail(any(Email.class));
        verify(passwordVerifier).matches("WrongPassword", "$2a$10$hashedPassword");
        verify(tokenGenerator, never()).generate(any(AuthUser.class));
    }

    @Test
    @DisplayName("Debe generar token con información correcta del usuario")
    void shouldGenerateTokenWithCorrectUserInfo() {
        // Given
        LoginRequest request = new LoginRequest("admin@example.com", "AdminPass123");

        User user = User.restore(
                UserId.generate(),
                new Name("Admin User"),
                new Email("admin@example.com"),
                new Password("$2a$10$hashedPassword"),
                Role.ADMIN,
                Instant.now()
        );

        when(userRepository.findByEmail(any(Email.class))).thenReturn(Optional.of(user));
        when(passwordVerifier.matches(anyString(), anyString())).thenReturn(true);
        when(tokenGenerator.generate(any(AuthUser.class))).thenReturn("jwt.admin.token");

        // When
        loginUseCase.execute(request);

        // Then
        ArgumentCaptor<AuthUser> authUserCaptor = ArgumentCaptor.forClass(AuthUser.class);
        verify(tokenGenerator).generate(authUserCaptor.capture());

        AuthUser capturedAuthUser = authUserCaptor.getValue();
        assertThat(capturedAuthUser.email()).isEqualTo("admin@example.com");
        assertThat(capturedAuthUser.role()).isEqualTo("ADMIN");
        assertThat(capturedAuthUser.password()).isEqualTo("$2a$10$hashedPassword");
    }

    @Test
    @DisplayName("Debe invocar cada componente exactamente una vez en login exitoso")
    void shouldInvokeEachComponentOnce() {
        // Given
        LoginRequest request = new LoginRequest("test@example.com", "TestPass");

        User user = User.restore(
                UserId.generate(),
                new Name("Test User"),
                new Email("test@example.com"),
                new Password("$2a$10$hashed"),
                Role.CLIENT,
                Instant.now()
        );

        when(userRepository.findByEmail(any(Email.class))).thenReturn(Optional.of(user));
        when(passwordVerifier.matches(anyString(), anyString())).thenReturn(true);
        when(tokenGenerator.generate(any(AuthUser.class))).thenReturn("jwt.token");

        // When
        loginUseCase.execute(request);

        // Then
        verify(userRepository, times(1)).findByEmail(any(Email.class));
        verify(passwordVerifier, times(1)).matches(anyString(), anyString());
        verify(tokenGenerator, times(1)).generate(any(AuthUser.class));
    }
}
