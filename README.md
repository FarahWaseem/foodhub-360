# FoodHub 360

[![Build](https://github.com/FarahWaseem/foodhub-360/actions/workflows/build.yml/badge.svg)](https://github.com/FarahWaseem/foodhub-360/actions/workflows/build.yml)

A restaurant ordering system built as Spring Boot microservices, with a React frontend in Arabic. University project for Advanced Software Engineering, Islamic University of Gaza.

## Services

| Service | Job | Port | Database |
| --- | --- | --- | --- |
| `customer-service` | Accounts, sign-in, loyalty points | 8081, gRPC 9090 | PostgreSQL |
| `order-service` | Orders, status timeline, totals | 8083 | MongoDB |
| `restaurant-service` | Restaurants, branches, categories, menu items, image uploads | 8083 | MongoDB |
| `eureka-server` | Service discovery | 8761 | None |
| `frontend` | Customer pages and admin screens | 3000 | None |

## How the services talk

- **REST** for the frontend, and for the order service to check a customer and add loyalty points
- **gRPC** when a GraphQL query asks for the customer of an order
- **GraphQL** on the customer and order services, with the same role rules as REST
- **Eureka** so services can find each other by name

## Main features

- Sign-in with JWT, BCrypt password hashing and role checks
- Redis cache for customers, orders and restaurant data, cleared when the data changes
- Order total, tax and delivery fee calculated on the server
- Loyalty levels from Bronze to Platinum, based on points
- Input validation and one error format for all endpoints
- API documentation with Swagger UI

## Built with

Java 21, Spring Boot 3.2, Spring Cloud, Spring Security, Spring for GraphQL, PostgreSQL, MongoDB, Redis, gRPC, Docker Compose, React 18, TypeScript, Tailwind CSS, JUnit 5, Mockito, Testcontainers

## Run it

You need Docker.

```bash
git clone https://github.com/FarahWaseem/foodhub-360.git
cd foodhub-360
cp env.example .env
docker compose up --build
```

Then open:

- Frontend: <http://localhost:3000>
- Eureka dashboard: <http://localhost:8761>
- Customer API docs: <http://localhost:8081/swagger-ui/index.html>
- Order API docs: <http://localhost:8083/swagger-ui/index.html>

The passwords and keys in `env.example` are for local use only. Change them before running the system anywhere else.

## Test it

```bash
cd foodhub-360
mvn verify
```

The integration tests start PostgreSQL with Testcontainers, so Docker must be running.

## Limits

- The restaurant and admin screens show sample data. Accounts and orders use the real services.
- `restaurant-service` isn't part of the Docker Compose setup yet.
- Item prices come with the order request. The order service doesn't check them against the menu yet.
- Payment methods are saved with the order, but no payment is taken.
- Any signed-in customer who knows an order's ID can open that order.
- Endpoints under `/internal` have no sign-in check, so they must stay inside the private network.
