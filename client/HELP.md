# Getting Started — Client microservice

The client service owns the `Client` (a `Person`) domain and exposes CRUD endpoints
under `/api/clients`. It runs on port `8001` and uses an in-memory H2 database by
default, so no external database is needed for local runs or tests.

### Run

```
./mvnw spring-boot:run
```

### Test

```
./mvnw test
```

### Endpoints

| Method | Path               | Description                       |
|--------|--------------------|-----------------------------------|
| GET    | /api/clients       | List all clients                  |
| GET    | /api/clients/{id}  | Get a client by id                |
| POST   | /api/clients       | Create a client                   |
| PUT    | /api/clients/{id}  | Full update of a client           |
| PATCH  | /api/clients/{id}  | Partial update (isActive)         |
| DELETE | /api/clients/{id}  | Delete a client                   |

### Reference Documentation

* [Spring Boot Maven Plugin](https://docs.spring.io/spring-boot/docs/2.4.2/maven-plugin/reference/html/)
* [Spring Data JPA](https://docs.spring.io/spring-boot/docs/2.4.2/reference/htmlsingle/#boot-features-jpa-and-spring-data)
* [Validation](https://docs.spring.io/spring-boot/docs/2.4.2/reference/htmlsingle/#boot-features-validation)
