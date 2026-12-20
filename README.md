# Tiny URL User Service

A learning project for the user-management service in a tiny URL system. The service exposes REST APIs for signing up users, viewing a profile, submitting GDPR requests, and viewing the links associated with a user's dashboard.

This is a starter template: endpoints return sample data only. There is no database, authentication, input validation, or actual GDPR processing yet.

## Requirements

- Java 17 or newer
- Maven 3.6 or newer

## Run locally

```shell
mvn spring-boot:run
```

Maven generates the Spring API interfaces and request/response models from `openapi/user-service.yaml` before compiling. To generate them without starting the service, run:

```shell
mvn generate-sources
```

Generated files are placed under `target/generated-sources/openapi`; edit the OpenAPI specification rather than changing those generated files. The service starts at `http://localhost:8080`.

## API examples

### Sign up

```shell
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Alex Example\",\"email\":\"alex@example.com\"}"
```

Returns a sample user profile with HTTP `201 Created`.

### Get a user profile

```shell
curl http://localhost:8080/api/users/user-123
```

### Submit GDPR requests

Request a data export:

```shell
curl -X POST http://localhost:8080/api/users/user-123/gdpr/export-requests
```

Request account erasure:

```shell
curl -X POST http://localhost:8080/api/users/user-123/gdpr/erasure-requests
```

Both endpoints return a sample `accepted` response; they do not process or store a request.

### View dashboard links

```shell
curl http://localhost:8080/api/users/user-123/dashboard/links
```

Returns a sample list of links and click counts for the user's dashboard.

## Project layout

```text
openapi/
  user-service.yaml
src/main/java/com/tinyurl/userservice/
  UserServiceApplication.java
  controller/
  service/
target/generated-sources/openapi/
  .../api/       generated Spring API interfaces
  .../model/     generated request and response models
```

The OpenAPI specification defines the routes and data models. OpenAPI Generator creates the API interfaces and models, which the controller classes implement; the service provides sample responses. This structure can be extended with persistence, authentication, and real business logic as you learn.
