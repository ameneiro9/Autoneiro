# App compraventa de vehiculos.

Backend del proyecto de fin de grado para una plataforma web de vehiculos de segunda mano.

## Estado actual:

- Proyecto SpringBoot creado y configurado
- Dependencias principales:
    - Spring Boot Web
    - Spring Data JPA
    - PostgreSQL
    - Lombok
    - Mapstruck
- Maven configurado y probado
- Docker operativo con contenedor PostgreSQL levantado
- Conexion a base de datos configurada en "application.properties"
- Slice User terminado
- Slice Vehicle terminado
- Flyway y tablas creadas para un primer arranque
- Pruebas en swuagger finalizadas correctamente.

## Requisitos

- Java 17
- Maven
- Docker
- PostgreSQL
- Intelli J IDEA

## Configuracion de la BD

- Aplicacion utilizada Postgre SQL.
  spring.datasource.url=jdbc:postgresql://localhost:5432/coches
  spring.datasource.username=admin
  spring.datasource.password=123456

## Ejecucion del proyecto

1. Levantar el contenedor PostgreSQL "docker compose up"
2. npm install, npm run dev
3. Ejecutar la aplicacion (RUN) "play"
   La aplicacion se inciara en: http://localhost:8080

