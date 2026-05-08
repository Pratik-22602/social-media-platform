# Microservices Social Media Platform

Production-minded full-stack reference architecture with React frontend and Spring Cloud microservices.

## Services

- `config-server` (8888): Distributed configuration (Spring Cloud Config)
- `service-discovery` (8761): Eureka registry
- `api-gateway` (8080): Entry point, routing, rate limits, circuit breaker
- `user-service` (8081): Users, profiles, followers
- `post-service` (8082): Posts and publish post-created events
- `notification-service` (8083): Notification inbox + event consumer
- `chat-service` (8084): Real-time chat with WebSocket/STOMP
- `media-service` (8085): Media upload metadata and storage adapter
- `analytics-service` (8086): Event ingestion and aggregated metrics
- `frontend` (3000): React app (Context API + Hooks)

## Platform Features

- API Gateway routing via Spring Cloud Gateway
- Service discovery with Eureka
- Distributed configuration via Config Server
- Inter-service async messaging via RabbitMQ
- Real-time updates via WebSocket (chat + notifications)
- Resilience patterns with Resilience4j (timeouts, retries, circuit breaker)
- Distributed tracing with Micrometer + Zipkin
- Centralized logging stack (ELK containers included)
- Docker compose orchestration and Kubernetes manifests

## Quick Start

```bash
# from repository root
docker compose up --build
```

Open:
- Frontend: http://localhost:3000
- Gateway: http://localhost:8080
- Eureka: http://localhost:8761
- RabbitMQ UI: http://localhost:15672 (guest/guest)
- Zipkin: http://localhost:9411
- Kibana: http://localhost:5601

## Local Service Development

Each Spring service includes:
- `pom.xml`
- `Dockerfile`
- `src/main/resources/application.yml`
- minimal controller/service/domain components

Run individual services with Maven:

```bash
mvn spring-boot:run
```
