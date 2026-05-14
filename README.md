# powerproject

Two Spring Boot microservices:

- `userservice` on port `8080`
- `deviceservice` on port `8081`

Both services use MySQL in local Docker and can be built together from the repo root.

## Run with Maven

1. Start MySQL:

```bash
docker compose up -d mysql
```

2. Run the services in separate terminals:

```bash
mvn -f userservice/pom.xml spring-boot:run
mvn -f deviceservice/pom.xml spring-boot:run
```

## Run the full stack

```bash
docker compose up --build
```

## Build everything

```bash
mvn test
```
