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
2. Ejecutar la aplicacion (RUN) "play"
   La aplicacion se inciara en: http://localhost:8080

### Proximos pasos:

- Crear slice "User", "Log"
- Tablas: Vehicle, User, Logs, Favoritos
- Implementar repositorio JPA
- Crear enpoints REST

### Estructura:

vehicle
├─ application
│ └─ Service.java
├─ domain
│ ├─ model
│ │ ├─ .java
│ │ ├─ Enum.java
│ │ ├─
│ └─ port
│ ├─ in
│ │ └─ UseCase.java
│ └─ out
│ └─ Repository.java
└─ infrastructure
├─ controller
│ └─ Controller.java
├─ mapper
│ └─ Mapper.java
└─ persistence
├─ entity
│ └─ Entity.java
└─ repository
├─ JpaRepository.java
└─ RepositoryImpl.java