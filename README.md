# Aviso sobre el Estado del Proyecto

Este proyecto se encuentra actualmente en desarrollo activo. La funcionalidad principal está completamente implementada y operativa.

---

# BuildGate - Sistema de Control de Acceso Inteligente

BuildGate es un sistema de control de acceso construido con Spring Boot y principios de Clean Arquitecture. Proporciona gestión de acceso temporal mediante códigos QR para edificios con autenticación JWT y autorización basada en roles.

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.3-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Tests](https://img.shields.io/badge/Tests-39%20passing-success.svg)](src/test)

## Características

BuildGate proporciona la siguiente funcionalidad:

### Actualmente Implementado

- **Gestión de Usuarios** - Operaciones CRUD completas con control de acceso basado en roles (ADMIN, CLIENT)
- **Autenticación JWT** - Autenticación segura basada en tokens con hash de contraseñas BCrypt
- **Gestión de Edificios** - Registro y administración de múltiples edificios
- **Códigos QR Temporales** - Generación de códigos de acceso con tiempo limitado (expiración de 5 minutos)
- **Verificación de Acceso** - Validación de códigos QR de un solo uso con verificación de expiración
- **Validación de Entrada** - Bean Validation en todos los DTOs
- **Manejo de Excepciones** - Excepciones de dominio personalizadas con códigos de estado HTTP apropiados
- **Documentación de API** - Documentación interactiva Swagger/OpenAPI
- **Pruebas Unitarias** - Pruebas que cubren casos de uso y lógica de dominio

### Arquitectura

El proyecto sigue Domain-Driven Design con Arquitectura Hexagonal:

```
features/
├── domain/          # Lógica de negocio y entidades
├── application/     # Casos de uso y DTOs
└── infrastructure/  # Controladores, persistencia, seguridad
```

**Stack Tecnológico:** Java 17, Spring Boot 4.0, Spring Security, Spring Data JPA, MySQL, JWT, Maven, Lombok

## Instalación

### Requisitos

- Java 17+
- MySQL 9.5+
- Maven 3.6+

## Roadmap

Mejoras futuras planificadas:

- **Protección de Endpoints con JWT** - Asegurar todos los endpoints con validación de token
- **Permisos Usuario-Edificio** - Sistema de autorización granular
- **Logs de Auditoría de Acceso** - Rastrear todos los intentos y accesos exitosos
- **Paginación** - Implementar en endpoints de listado
- **Rate Limiting** - Protección contra abuso de la API
- **Notificaciones por Email** - Sistema de alertas para eventos de acceso
- **Refresh Tokens** - Gestión de sesiones extendida

## Estructura del Proyecto

```
BuildGate/
├── src/main/java/
│   └── com/javierortiz/buildgate/
│       ├── features/
│       │   ├── users/
│       │   ├── buildings/
│       │   ├── accesscode/
│       │   └── auth/
│       ├── security/
│       └── shared/
├── src/test/java/
│   └── (pruebas unitarias)
├── README.md
├── GUIA_USO.md
└── pom.xml
```

## Autor

**Javier Ortiz Miss**

- GitHub: [@Javier-de-Jesus-Ortiz-Miss](https://github.com/Javier-de-Jesus-Ortiz-Miss)
- LinkedIn: [@javierortizmiss](https://www.linkedin.com/in/javierortizmiss/)


