# Spring Cloud Microservices Platform

A distributed microservices architecture demonstrating enterprise backend patterns: service discovery, centralized configuration, API gateway routing, JWT authentication, and container orchestration.

## Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         API Gateway                             │
│                    (JWT Validation, Routing)                    │
└─────────────────────────────────────────────────────────────────┘
                                │
        ┌───────────────────────┼───────────────────────┐
        │                       │                       │
        ▼                       ▼                       ▼
┌───────────────┐      ┌───────────────┐      ┌───────────────┐
│  Auth Service │      │  Department   │      │   Employee    │
│  (JWT Issue)  │      │   Service     │      │   Service     │
└───────────────┘      └───────────────┘      └───────────────┘
        │                       │                       │
        └───────────────────────┼───────────────────────┘
                                │
        ┌───────────────────────┼───────────────────────┐
        ▼                       ▼                       ▼
┌───────────────┐      ┌───────────────┐      ┌───────────────┐
│    Eureka     │      │ Config Server │      │    Zipkin     │
│   (Discovery) │      │ (Centralized) │      │   (Tracing)   │
└───────────────┘      └───────────────┘      └───────────────┘
```

## Tech Stack

- **Java 25** / **Spring Boot 3.5** / **Spring Cloud 2025.0**
- **Spring Cloud Gateway** - API routing and JWT validation
- **Netflix Eureka** - Service discovery and load balancing
- **Spring Cloud Config** - Centralized configuration
- **Spring Security** - JWT authentication (HS256)
- **PostgreSQL** - User persistence
- **Docker / Docker Compose** - Containerization and orchestration
- **Zipkin** - Distributed tracing

## Services Overview

| Service | Port | Description |
|---------|------|-------------|
| API Gateway | 8060 | Entry point, JWT validation, routing |
| Auth Service | 8082 | User registration, JWT issuance |
| Department Service | 8081 | Department CRUD, inter-service calls |
| Employee Service | 8083 | Employee CRUD |
| Service Registry | 8761 | Eureka server for service discovery |
| Config Server | 8088 | Centralized configuration |
| PostgreSQL | 5432 | User database |
| Zipkin | 9411 | Distributed tracing UI |

## Running Locally

### Prerequisites

- Docker and Docker Compose
- Java 25 (for local development without Docker)

### Quick Start with Docker

1. Clone the repository:
```bash
git clone https://github.com/rohitkunta/spring-microservices.git
cd spring-microservices
```

2. Create a `.env` file from the example:
```bash
cp .env.example .env
```

3. Edit `.env` with your passwords:
```env
DB_PASSWORD=your-secure-password
JWT_SECRET=your-256-bit-secret-key-here-minimum-32-characters
```

4. Run with Docker Compose:
```bash
docker-compose up --build
```

5. Wait for all services to start (health checks ensure proper ordering)

6. Access services:
   - **Eureka Dashboard**: http://localhost:8761
   - **Zipkin Tracing**: http://localhost:9411
   - **API Gateway**: http://localhost:8060

## Testing the API

### 1. Register a User

```bash
curl -X POST http://localhost:8060/auth/signup \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"password123","role":"USER"}'
```

### 2. Login to Get JWT Token

```bash
curl -X POST http://localhost:8060/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"password123"}'
```

Response:
```json
{"jwt":"eyJhbGciOiJIUzI1NiJ9..."}
```

### 3. Access Protected Endpoints

```bash
# Get all departments (requires JWT)
curl http://localhost:8060/departments \
  -H "Authorization: Bearer <your-jwt-token>"

# Get departments with employees (inter-service call)
curl http://localhost:8060/departments/with-employees \
  -H "Authorization: Bearer <your-jwt-token>"

# Get all employees
curl http://localhost:8060/employees \
  -H "Authorization: Bearer <your-jwt-token>"
```

## Key Features

### Gateway-Edge Security
JWT validation happens at the API Gateway level. The Auth Service issues tokens, and the Gateway validates them independently using a shared secret—no inter-service calls for authentication. This enables stateless, horizontally scalable security.

### Service Discovery
Services register with Eureka on startup. The Gateway and inter-service clients use logical service names (e.g., `lb://employee-service`) for routing, with Eureka handling instance resolution and load balancing.

### Centralized Configuration
All service configurations live in the Config Server. Services pull their config on startup, enabling environment-agnostic deployments and centralized secret management.

### Inter-Service Communication
Department Service calls Employee Service using a typed HTTP interface (`@HttpExchange`) with a load-balanced WebClient, demonstrating service-to-service communication patterns.

### Distributed Tracing
All services report traces to Zipkin with 100% sampling. You can follow a request from Gateway → Department → Employee and identify latency bottlenecks.

### Container Orchestration
Docker Compose orchestrates all 8 containers with:
- Multi-stage Dockerfiles (JDK for build, JRE for runtime)
- Health checks on all services
- Dependency ordering (Config → Registry → Services → Gateway)
- Shared Docker network for inter-container communication

## Project Structure

```
spring-microservices/
├── api-gateway/           # Spring Cloud Gateway + JWT validation
├── auth-service/          # User auth + JWT issuance
├── config-server/         # Centralized configuration
│   └── src/.../config/    # Service configuration files
├── department-service/    # Business service
├── employee-service/      # Business service
├── service-registry/      # Eureka Server
├── docker-compose.yml     # Container orchestration
├── .env.example           # Environment variable template
└── README.md
```

## Configuration

Service configurations are in `config-server/src/main/resources/config/`:
- `api-gateway.yaml` - Gateway routes and JWT config
- `auth-service.yaml` - Database and JWT config
- `department-service.yaml` - Service port and Eureka config
- `employee-service.yaml` - Service port and Eureka config

## Stopping the Application

```bash
# Stop all containers
docker-compose down

# Stop and remove volumes (clears database)
docker-compose down -v
```

## License

MIT
