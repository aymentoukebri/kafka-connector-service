# Kafka Connector Service

A production-ready Spring Boot 4 microservice for managing Kafka connectors.

## Tech Stack

- **Java 21**
- **Spring Boot 4.0.3**
- **Maven**
- **Springdoc OpenAPI 3.0.1** (Swagger UI)

## Project Structure

```
src/main/java/com/kafka/connector/
├── KafkaConnectorServiceApplication.java   # Entry point
├── config/                                  # Configuration beans
│   └── OpenApiConfig.java
├── controller/                              # REST controllers
│   └── HealthController.java
├── exception/                               # Global error handling
│   └── GlobalExceptionHandler.java
├── model/                                   # DTOs
│   └── PingResponse.java
└── service/                                 # Business logic
    └── HealthService.java
```

## Prerequisites

- Java 21+
- Maven 3.9+

## Running Locally

```bash
# Build
./mvnw clean package

# Run
./mvnw spring-boot:run

# Or run the jar directly
java -jar target/kafka-connector-service-0.0.1-SNAPSHOT.jar
```

The service starts on port **8080** by default.

## Available Endpoints

| Endpoint | Description |
|---|---|
| `GET /api/health/ping` | Service health check |
| `GET /actuator/health` | Actuator health (liveness/readiness) |
| `GET /actuator/health/liveness` | Kubernetes liveness probe |
| `GET /actuator/health/readiness` | Kubernetes readiness probe |
| `GET /swagger-ui.html` | Swagger UI |
| `GET /v3/api-docs` | OpenAPI spec (JSON) |

## Configuration

Environment variables for customization:

| Variable | Default | Description |
|---|---|---|
| `SERVER_PORT` | `8080` | Server port |
| `LOG_LEVEL_ROOT` | `INFO` | Root log level |
| `LOG_LEVEL_APP` | `INFO` | Application log level |
| `ACTUATOR_HEALTH_DETAILS` | `when-authorized` | Health endpoint detail visibility |

## Kubernetes Probes

The service exposes liveness and readiness probes for Kubernetes:

```yaml
livenessProbe:
  httpGet:
    path: /actuator/health/liveness
    port: 8080
readinessProbe:
  httpGet:
    path: /actuator/health/readiness
    port: 8080
```
