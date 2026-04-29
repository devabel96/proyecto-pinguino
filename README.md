# Pingüino 🐧
Aplicación web de gestión de gastos personales. Proyecto final del Grado Superior en Desarrollo de Aplicaciones Web (DAW) — **ILERNA Online**.

## Descripción
Pingüino permite al usuario registrar, consultar, editar y eliminar sus gastos personales organizados por categorías. Cuenta con autenticación segura mediante **JWT** (JSON Web Tokens) y una interfaz minimalista desarrollada con CSS puro para demostrar habilidades en diseño nativo.

## Estructura del repositorio
Proyecto-Pingüino/
├── Backend/        # API REST — Spring Boot & Java
├── Frontend/       # Interfaz de usuario — HTML, CSS y JS Vanilla
└── Base de datos/  # Script SQL para la creación del esquema

Stack tecnológico
Backend
Java 17 (LTS)

Spring Boot 3.x / 4.x

Spring Security con autenticación JWT (jjwt 0.11.5)

JPA / Hibernate para persistencia

MySQL como motor de base de datos

Frontend
HTML5 / CSS3 (Sin frameworks como Bootstrap o Tailwind)

JavaScript (ES6+) para lógica y consumo de API

Google Fonts (Fuentes: Inter y Faustina)

Funcionalidades
✅ Registro e inicio de sesión seguro con JWT.

✅ CRUD completo de gastos (Crear, Leer, Actualizar, Borrar).

✅ Categorización dinámica por usuario.

✅ Filtros avanzados por mes y búsqueda por texto.

✅ Resumen mensual automático con desglose de gastos.

✅ Protección de rutas y cierre de sesión.

Instalación y despliegue
1. Base de datos
Importa el script SQL en tu servidor MySQL (vía terminal o MySQL Workbench):

El archivo se encuentra en: Base de datos/gastos_personales.sql.

2. Backend (Servidor)
Abre la carpeta Backend en tu IDE (IntelliJ IDEA recomendado).

Configura tus credenciales de base de datos en src/main/resources/application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/gastos_personales
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD

Ejecuta la aplicación. El servidor estará disponible en http://localhost:8080.

3. Frontend (Cliente)
  1. Abre la carpeta Frontend en Visual Studio Code.

  2. Lanza el archivo login.html utilizando la extensión Live Server.

  3. La aplicación se ejecutará por defecto en http://127.0.0.1:5500.

Autor
Abel Rodríguez Figueroa.
