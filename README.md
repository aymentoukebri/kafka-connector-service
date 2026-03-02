# Kafka Connector Service

A production-ready Spring Boot 4 microservice for managing Kafka connectors.

## Tech Stack

- **Java 21**
- **Spring Boot 4.0.3**
- **Maven**
- **Springdoc OpenAPI 3.0.0** (Swagger UI)
- **Spring Kafka** (Admin Client)

## Project Structure

```
src/main/java/com/kafka/connector/
├── KafkaConnectorServiceApplication.java   # Entry point
├── config/
│   ├── KafkaAdminConfig.java               # AdminClient & KafkaAdmin beans
│   ├── KafkaHealthIndicator.java           # Kafka actuator health check
│   └── OpenApiConfig.java                  # Swagger configuration
├── controller/
│   ├── HealthController.java               # GET /api/health/ping
│   └── KafkaTopicController.java           # Kafka topic management endpoints
├── exception/
│   ├── GlobalExceptionHandler.java         # ProblemDetail error handling
│   └── TopicAlreadyExistsException.java
├── model/
│   ├── CreateTopicRequest.java             # Topic creation DTO
│   ├── CreateTopicResponse.java
│   ├── PingResponse.java
│   └── TopicExistsResponse.java
└── service/
    ├── HealthService.java
    └── KafkaTopicService.java              # Topic admin operations
```

## Prerequisites

- Java 21+
- Maven 3.9+
- Apache Kafka (running locally or accessible via `KAFKA_BOOTSTRAP_SERVERS`)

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
| `POST /api/kafka/topics` | Create a Kafka topic |
| `GET /api/kafka/topics/{name}/exists` | Check if a topic exists |
| `GET /actuator/health` | Actuator health (includes Kafka) |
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
| `KAFKA_BOOTSTRAP_SERVERS` | `localhost:9092` | Kafka broker addresses |
| `KAFKA_CLIENT_ID` | `kafka-connector-service` | Kafka client identifier |
| `KAFKA_ADMIN_TIMEOUT_MS` | `5000` | Admin operation timeout (ms) |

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
