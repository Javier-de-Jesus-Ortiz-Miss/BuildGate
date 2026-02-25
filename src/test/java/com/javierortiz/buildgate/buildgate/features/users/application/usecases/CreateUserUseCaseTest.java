package com.javierortiz.buildgate.buildgate.features.users.application.usecases;

import com.javierortiz.buildgate.buildgate.features.users.application.dto.CreateUserRequest;
import com.javierortiz.buildgate.buildgate.features.users.application.ports.PasswordEncoder;
import com.javierortiz.buildgate.buildgate.features.users.domain.enums.Role;
import com.javierortiz.buildgate.buildgate.features.users.domain.model.User;
import com.javierortiz.buildgate.buildgate.features.users.domain.repository.UserRepository;
import com.javierortiz.buildgate.buildgate.features.users.domain.valueobjects.Email;
import com.javierortiz.buildgate.buildgate.shared.exceptions.EmailAlreadyExistsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreateUserUseCase Tests")
class CreateUserUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private CreateUserUseCase createUserUseCase;

    @BeforeEach
    void setUp() {
        createUserUseCase = new CreateUserUseCase(userRepository, passwordEncoder);
    }

    @Test
    @DisplayName("Debe crear un usuario exitosamente cuando el email no existe")
    void shouldCreateUserSuccessfully() {
        // Given
        CreateUserRequest request = new CreateUserRequest(
                "Juan Pérez",
                "juan@example.com",
                "SecurePass123",
                "CLIENT"
        );

        when(userRepository.existsByEmail(any(Email.class))).thenReturn(false);
        when(passwordEncoder.encode("SecurePass123")).thenReturn("$2a$10$hashedPassword");

        // When
        createUserUseCase.execute(request);

        // Then
        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());

        User savedUser = userCaptor.getValue();
        assertThat(savedUser.getName().value()).isEqualTo("Juan Pérez");
        assertThat(savedUser.getEmail().getValue()).isEqualTo("juan@example.com");
        assertThat(savedUser.getPassword().getValue()).isEqualTo("$2a$10$hashedPassword");
        assertThat(savedUser.getRole()).isEqualTo(Role.CLIENT);
    }

    @Test
    @DisplayName("Debe lanzar EmailAlreadyExistsException cuando el email ya existe")
    void shouldThrowEmailAlreadyExistsException() {
        // Given
        CreateUserRequest request = new CreateUserRequest(
                "Juan Pérez",
                "juan@example.com",
                "SecurePass123",
                "CLIENT"
        );

        when(userRepository.existsByEmail(any(Email.class))).thenReturn(true);

        // When & Then
        assertThatThrownBy(() -> createUserUseCase.execute(request))
                .isInstanceOf(EmailAlreadyExistsException.class)
                .hasMessageContaining("Email already registered: juan@example.com");

        verify(userRepository, never()).save(any(User.class));
        verify(passwordEncoder, never()).encode(anyString());
    }

    @Test
    @DisplayName("Debe encriptar la contraseña antes de guardar")
    void shouldEncryptPasswordBeforeSaving() {
        // Given
        CreateUserRequest request = new CreateUserRequest(
                "Admin User",
                "admin@example.com",
                "PlainPassword123",
                "ADMIN"
        );

        when(userRepository.existsByEmail(any(Email.class))).thenReturn(false);
        when(passwordEncoder.encode("PlainPassword123")).thenReturn("$2a$10$encryptedPass");

        // When
        createUserUseCase.execute(request);

        // Then
        verify(passwordEncoder).encode("PlainPassword123");
        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());

        assertThat(userCaptor.getValue().getPassword().getValue()).isEqualTo("$2a$10$encryptedPass");
    }

    @Test
    @DisplayName("Debe crear usuario con rol CLIENT correctamente")
    void shouldCreateUserWithClientRole() {
        // Given
        CreateUserRequest request = new CreateUserRequest(
                "Regular User",
                "user@example.com",
                "Password123",
                "CLIENT"
        );

        when(userRepository.existsByEmail(any(Email.class))).thenReturn(false);
        when(passwordEncoder.encode(anyString())).thenReturn("$2a$10$hashed");

        // When
        createUserUseCase.execute(request);

        // Then
        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());

        assertThat(userCaptor.getValue().getRole()).isEqualTo(Role.CLIENT);
    }

    @Test
    @DisplayName("Debe validar que el repositorio es llamado exactamente una vez")
    void shouldCallRepositorySaveOnce() {
        // Given
        CreateUserRequest request = new CreateUserRequest(
                "Test User",
                "test@example.com",
                "TestPass123",
                "CLIENT"
        );

        when(userRepository.existsByEmail(any(Email.class))).thenReturn(false);
        when(passwordEncoder.encode(anyString())).thenReturn("$2a$10$hashed");

        // When
        createUserUseCase.execute(request);

        // Then
        verify(userRepository, times(1)).existsByEmail(any(Email.class));
        verify(userRepository, times(1)).save(any(User.class));
        verify(passwordEncoder, times(1)).encode(anyString());
    }
}
