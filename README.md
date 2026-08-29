# Online Food Ordering System (Microservices)

A microservices-based food ordering application built with **Java, Spring Boot, Spring Cloud, REST APIs, and Oracle SQL**.

## Architecture

| Service | Port | Responsibility |
|---|---|---|
| `eureka-server` | 8761 | Service registry — all services register here for discovery |
| `api-gateway` | 8080 | Single entry point routing requests to the right microservice |
| `user-service` | 8081 | Customer registration & profile management |
| `restaurant-service` | 8082 | Restaurant & menu management |
| `order-service` | 8083 | Order placement/tracking; calls Payment Service via Feign |
| `payment-service` | 8084 | Simulated payment processing |

## Tech Stack
- Java 17, Spring Boot 3.2.5, Spring Cloud 2023.0.1
- Spring Web, Spring Data JPA, Spring Cloud Netflix Eureka, OpenFeign
- Oracle SQL (Oracle JDBC driver `ojdbc11`)
- Lombok, Bean Validation

## Running Locally

1. Start Oracle DB and update `application.yml` in each service with your DB credentials.
2. Start services in this order:
   ```bash
   cd eureka-server && mvn spring-boot:run
   cd api-gateway && mvn spring-boot:run
   cd user-service && mvn spring-boot:run
   cd restaurant-service && mvn spring-boot:run
   cd payment-service && mvn spring-boot:run
   cd order-service && mvn spring-boot:run
   ```
3. Access services through the gateway at `http://localhost:8080/api/...`
   or directly on their own ports.
4. Eureka dashboard: `http://localhost:8761`

## Sample REST Endpoints

**User Service**
- `POST /api/users` — register a user
- `GET /api/users/{id}` — get user by id

**Restaurant Service**
- `POST /api/restaurants` — add a restaurant
- `POST /api/restaurants/{id}/menu` — add a menu item
- `GET /api/restaurants/{id}/menu` — list menu items

**Order Service**
- `POST /api/orders` — place an order (triggers payment)
- `GET /api/orders/user/{userId}` — list a user's orders

**Payment Service**
- `POST /api/payments` — process a payment (called internally by Order Service)
- `GET /api/payments/order/{orderId}` — get payment status for an order

## Notes
- Each service has its own `pom.xml` and can be built/run independently (`mvn clean package`).
- Update the Oracle connection string, username, and password in each `application.yml` before running.
- `ddl-auto: update` will auto-create tables on first run — set to `validate` in production.
