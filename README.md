# spring-template

Interview-ready Spring Boot starter template for backend coding rounds.

This is intentionally small. It gives you the project shape, dependencies, PostgreSQL config, validation, and exception handling needed to start implementing a problem quickly. It is not a production platform template.

## Stack

- Java 21
- Spring Boot 3.5.x
- Maven Wrapper
- Spring Web
- Spring Data JPA
- PostgreSQL Driver
- Validation
- Lombok
- Spring Boot Test

## Project Structure

```text
src/main/java/dev/gautam/springtemplate
  Application.java
  controller/
  service/
  repository/
  entity/
  dto/
    request/
    response/
  mapper/
  config/
  exception/
  util/
```

The same package structure exists under `src/test/java/dev/gautam/springtemplate` for interview-specific tests.

## Request Lifecycle

Use the standard flow:

```text
Controller -> Service -> Repository -> Database
             |
             -> Mapper -> DTO
```

Controllers should stay thin: validate request DTOs, call a service, and return response DTOs.

Services own business rules and transaction boundaries when needed.

Repositories should be Spring Data JPA interfaces focused on persistence.

Mappers are manual classes or static methods. Do not add MapStruct unless the interview problem specifically benefits from it.

## DTO Convention

Keep request and response contracts separate:

```text
dto/request
dto/response
```

Use records for DTOs. Put validation annotations on request records:

```java
@NotBlank
@NotNull
@NotEmpty
@Positive
@Valid
```

Never expose JPA entities directly from controllers.

## PostgreSQL

Start PostgreSQL:

```bash
docker-compose up -d postgres
```

Default local connection:

```text
jdbc:postgresql://localhost:5432/spring_template
username: spring
password: spring
```

If the database was previously created with different credentials, Docker will keep the old password in the named volume. Reset it with:

```bash
docker-compose down -v
docker-compose up -d postgres
```

Override with environment variables:

```bash
DB_URL=jdbc:postgresql://localhost:5432/my_db \
DB_USERNAME=my_user \
DB_PASSWORD=my_password \
./mvnw spring-boot:run
```

## Running

```bash
./mvnw spring-boot:run
```

Run tests:

```bash
./mvnw test
```

## Exception Handling

`GlobalExceptionHandler` provides a minimal API error shape through `ErrorResponse`:

```text
message
timestamp
status
```

It handles runtime failures, illegal arguments, and validation errors. Add domain-specific exceptions only when the coding problem defines real business failure cases.

## Where To Add Later

- Kafka: add dependencies and producer/consumer config under `config`, then message handlers in problem-specific packages.
- Redis: add Redis dependencies/config under `config`, then cache usage in services.
- Security: add Spring Security config under `config`; keep authentication DTOs in `dto/request` and `dto/response`.
- Flyway: add Flyway dependencies and migrations under `src/main/resources/db/migration`.

## Design Principles

- Constructor injection
- Thin controllers
- Business logic in services
- Repository pattern
- DTO pattern
- Manual mapping
- Validation at the API boundary
- Global exception handling
- No sample domain code
- No unnecessary enterprise patterns
