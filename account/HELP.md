# Getting Started — Account microservice

The account service owns the `Account` and `Transaction` domain. It exposes CRUD
endpoints under `/api/accounts`, transaction registration under `/api/transactions`,
and a bank-statement report. It runs on port `8000` and uses an in-memory H2 database
by default, so no external database is needed for local runs or tests.

### Run

```
./mvnw spring-boot:run
```

### Test

```
./mvnw test
```

### Endpoints

| Method | Path                                                                                   | Description                          |
|--------|----------------------------------------------------------------------------------------|--------------------------------------|
| GET    | /api/accounts                                                                          | List all accounts                    |
| GET    | /api/accounts/{id}                                                                     | Get an account by id                 |
| POST   | /api/accounts                                                                          | Create an account                    |
| PUT    | /api/accounts/{id}                                                                     | Full update of an account            |
| PATCH  | /api/accounts/{id}                                                                     | Partial update (isActive)            |
| DELETE | /api/accounts/{id}                                                                     | Delete an account                    |
| GET    | /api/transactions                                                                      | List all transactions                |
| GET    | /api/transactions/{id}                                                                 | Get a transaction by id              |
| POST   | /api/transactions                                                                      | Register a deposit (+) / withdrawal (-) |
| GET    | /api/transactions/client/{clientId}/report?dateTransactionStart=&dateTransactionEnd=   | Bank statement report by date range  |

A withdrawal that would drive the balance below zero is rejected with HTTP 400
("Insufficient funds").

### Reference Documentation

* [Spring Boot Maven Plugin](https://docs.spring.io/spring-boot/docs/2.4.2/maven-plugin/reference/html/)
* [Spring Data JPA](https://docs.spring.io/spring-boot/docs/2.4.2/reference/htmlsingle/#boot-features-jpa-and-spring-data)
* [Validation](https://docs.spring.io/spring-boot/docs/2.4.2/reference/htmlsingle/#boot-features-validation)
