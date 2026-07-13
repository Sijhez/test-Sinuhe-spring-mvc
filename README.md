# test-Sinuhe-spring-mvc

Aplicación web CRUD de usuarios construida con **Spring Boot 4** (Spring MVC + Spring Data JPA + Thymeleaf), usando **MySQL** como base de datos.

## Stack

- Java 21
- Spring Boot 4.1.0 (`spring-boot-starter-webmvc`, `spring-boot-starter-data-jpa`, `spring-boot-starter-thymeleaf`)
- Hibernate ORM (vía Spring Data JPA)
- MySQL (`mysql-connector-j`)
- Maven (con wrapper `mvnw`)

## Estructura del proyecto

```
src/main/java/com/sinuhe/test/springboot/
├── SpringbootApplication.java      # clase principal
├── entities/User.java              # entity JPA
├── repositories/UserRepository.java # CrudRepository<User, Long>
├── services/UserService.java       # interfaz del servicio
├── services/UserServiceImpl.java   # implementación
└── controllers/UserController.java # controlador MVC (/users)

src/main/resources/
├── application.properties          # config de datasource
└── templates/
    ├── index.html                  # página de bienvenida
    └── form.html                   # formulario de creación/edición de usuario
```

## Cómo correr la aplicación

### 1. Prerrequisitos

- JDK 21
- Una instancia de MySQL corriendo en `localhost:3306`

### 2. Crear la base de datos

```sql
CREATE DATABASE test_sinuhe_db;
```

### 3. Configurar credenciales

Editar `src/main/resources/application.properties` si tu usuario/contraseña de MySQL son distintos a los valores por defecto:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/test_sinuhe_db
spring.datasource.username=root
spring.datasource.password=123456
```

### 4. Levantar la aplicación

```bash
./mvnw spring-boot:run
```

La app queda disponible en `http://localhost:8080/users/`.

> Nota: `spring.jpa.hibernate.ddl-auto` no está configurado (Hibernate no gestiona el esquema automáticamente), así que las tablas se crean/alteran manualmente vía SQL — ver esquema abajo.

## Rutas principales

| Método | Ruta            | Descripción                          |
|--------|-----------------|---------------------------------------|
| GET    | `/users/`        | Página de bienvenida                  |
| GET    | `/users/form`    | Formulario para crear un usuario      |
| POST   | `/users`         | Crea o actualiza un usuario           |

> El listado de usuarios, la edición por ID y el borrado (`UserService.findById` / `deleteUser`) todavía están sin implementar (son stubs) — quedan pendientes como próximos pasos.

## Esquema de la base de datos

Base de datos: `test_sinuhe_db`

### Tabla `users`

| Columna     | Tipo         | Null | Key | Notas                                                                 |
|-------------|--------------|------|-----|------------------------------------------------------------------------|
| `id`        | INT          | NO   | PK  | `AUTO_INCREMENT`                                                       |
| `name`      | VARCHAR(45)  | YES  |     |                                                                          |
| `birthDate` | VARCHAR(45)  | YES  |     | Se guarda como texto en formato `dd/MM/yyyy`. Mapeado con `@Column(name = "\`birthDate\`")` para evitar que Hibernate lo transforme a `birth_date`. |
| `email`     | VARCHAR(45)  | YES  |     |                                                                          |
| `genre`     | VARCHAR(45)  | YES  |     | Valores esperados: `Masculino` / `Femenino`                            |
| `hobby`     | VARCHAR(45)  | YES  |     | Los 4 campos de hobbies del formulario se combinan en un solo string separado por comas (`"Leer, Correr, ..."`). |

DDL de referencia:

```sql
CREATE TABLE users (
    id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(45),
    birthDate VARCHAR(45),
    email VARCHAR(45),
    genre VARCHAR(45),
    hobby VARCHAR(45),
    PRIMARY KEY (id)
);
```