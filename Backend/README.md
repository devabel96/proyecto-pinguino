# Pingüino — Backend

Gestor de gastos personales. API REST desarrollada con Java 17 y Spring Boot.

## Requisitos previos

- Java 17 LTS
- MySQL Server
- IntelliJ IDEA

## Configuración

1. Importa el script `gastos_personales.sql` en MySQL.
2. Abre `src/main/resources/application.properties` y configura:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gastos_personales
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

## Ejecución

Abre el proyecto en IntelliJ IDEA y ejecuta `GestorGastosApplication.java`.

El servidor arranca en `http://localhost:8080`.

## Stack

- Java 17
- Spring Boot 4.0.3
- Spring Security + JWT
- JPA / Hibernate
- MySQL
