# Restaurant Service

Restaurant Service is a microservice for managing restaurants, menus, categories, menu items, and branches in the FoodHub 360 platform.

## Features

### Restaurant Management
- Create, read, update, and delete restaurants
- Search restaurants by name, cuisine, city, and rating
- Featured restaurants support
- Restaurant status management (active/inactive)
- Owner-based restaurant filtering

### Category Management
- Create and manage menu categories
- Category ordering and sorting
- Active/inactive category status

### Menu Item Management
- Create and manage menu items
- Menu item variants (sizes, options)
- Add-ons and customizations
- Nutritional information
- Dietary filters (vegetarian, vegan, gluten-free)
- Price range filtering
- Item availability management

### Branch Management
- Multi-branch support for restaurants
- Branch-specific operating hours
- Location-based branch filtering

### File Upload
- Image upload for restaurants, menu items, and categories
- Secure file storage
- File size and type validation

## Tech Stack

- **Framework**: Spring Boot 3.2.12
- **Language**: Java 21
- **Database**: MongoDB
- **Cache**: Redis
- **Service Discovery**: Eureka
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Security**: Spring Security

## Prerequisites

- Java 21
- Maven 3.9+
- MongoDB 7.0+
- Redis 7.0+
- Eureka Server (running on port 8761)

## Installation

### 1. Clone the repository

```bash
git clone <repository-url>
cd foodhub-360/restaurant-service
```

### 2. Configure application properties

Edit `src/main/resources/application.yml` and update the following:

```yaml
spring:
  data:
    mongodb:
      host: localhost
      port: 27017
      database: restaurant_db
      username: foodhub
      password: foodhub123
  
  redis:
    host: localhost
    port: 6379
```

### 3. Build the project

```bash
mvn clean install
```

### 4. Run the service

```bash
mvn spring-boot:run
```

Or run the JAR:

```bash
java -jar target/restaurant-service-0.0.1-SNAPSHOT.jar
```

## Running with Docker

### Build the Docker image

```bash
docker build -t restaurant-service .
```

### Run with Docker Compose

From the root `foodhub-360` directory:

```bash
docker-compose up restaurant-service
```

## API Endpoints

### Base URL
```
http://localhost:8083/api/restaurant
```

### Restaurants

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/restaurants` | Get all active restaurants | No |
| GET | `/restaurants/{id}` | Get restaurant by ID | No |
| GET | `/restaurants/featured` | Get featured restaurants | No |
| GET | `/restaurants/search?name={name}` | Search restaurants by name | No |
| GET | `/restaurants/cuisine?cuisineTypes={types}` | Get restaurants by cuisine | No |
| GET | `/restaurants/city/{city}` | Get restaurants by city | No |
| GET | `/restaurants/owner/{ownerId}` | Get restaurants by owner | Yes (Owner/Admin) |
| POST | `/restaurants` | Create a new restaurant | Yes (Owner/Admin) |
| PUT | `/restaurants/{id}` | Update restaurant | Yes (Owner/Admin) |
| DELETE | `/restaurants/{id}` | Delete restaurant | Yes (Admin) |
| PATCH | `/restaurants/{id}/toggle-status` | Toggle restaurant status | Yes (Owner/Admin) |

### Categories

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/categories/restaurant/{restaurantId}` | Get categories by restaurant | No |
| GET | `/categories/restaurant/{restaurantId}/active` | Get active categories | No |
| GET | `/categories/{id}` | Get category by ID | No |
| POST | `/categories` | Create a new category | Yes (Owner/Admin) |
| PUT | `/categories/{id}` | Update category | Yes (Owner/Admin) |
| DELETE | `/categories/{id}` | Delete category | Yes (Owner/Admin) |
| PATCH | `/categories/{id}/toggle-status` | Toggle category status | Yes (Owner/Admin) |

### Menu Items

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/menu-items/restaurant/{restaurantId}` | Get menu items by restaurant | No |
| GET | `/menu-items/restaurant/{restaurantId}/available` | Get available menu items | No |
| GET | `/menu-items/category/{categoryId}` | Get menu items by category | No |
| GET | `/menu-items/category/{categoryId}/available` | Get available items by category | No |
| GET | `/menu-items/{id}` | Get menu item by ID | No |
| GET | `/menu-items/restaurant/{restaurantId}/search?name={name}` | Search menu items | No |
| GET | `/menu-items/restaurant/{restaurantId}/vegetarian` | Get vegetarian items | No |
| GET | `/menu-items/restaurant/{restaurantId}/vegan` | Get vegan items | No |
| GET | `/menu-items/restaurant/{restaurantId}/price-range?minPrice={min}&maxPrice={max}` | Get items by price range | No |
| POST | `/menu-items` | Create a new menu item | Yes (Owner/Admin) |
| PUT | `/menu-items/{id}` | Update menu item | Yes (Owner/Admin) |
| DELETE | `/menu-items/{id}` | Delete menu item | Yes (Owner/Admin) |
| PATCH | `/menu-items/{id}/toggle-availability` | Toggle item availability | Yes (Owner/Admin) |

### Branches

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| GET | `/branches/restaurant/{restaurantId}` | Get branches by restaurant | No |
| GET | `/branches/restaurant/{restaurantId}/active` | Get active branches | No |
| GET | `/branches/{id}` | Get branch by ID | No |
| GET | `/branches/city/{city}` | Get branches by city | No |
| POST | `/branches` | Create a new branch | Yes (Owner/Admin) |
| PUT | `/branches/{id}` | Update branch | Yes (Owner/Admin) |
| DELETE | `/branches/{id}` | Delete branch | Yes (Owner/Admin) |
| PATCH | `/branches/{id}/toggle-status` | Toggle branch status | Yes (Owner/Admin) |

### File Upload

| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | `/uploads` | Upload a file | Yes (Owner/Admin) |
| GET | `/uploads/{fileName}` | Download/view file | No |
| DELETE | `/uploads/{fileName}` | Delete file | Yes (Owner/Admin) |

## API Documentation

Interactive API documentation is available at:

```
http://localhost:8083/api/restaurant/swagger-ui.html
```

OpenAPI specification:

```
http://localhost:8083/api/restaurant/v3/api-docs
```

## Health Check

```
http://localhost:8083/api/restaurant/actuator/health
```

## Configuration

### Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| MONGODB_HOST | MongoDB host | localhost |
| MONGODB_PORT | MongoDB port | 27017 |
| MONGODB_DATABASE | MongoDB database | restaurant_db |
| MONGODB_USERNAME | MongoDB username | foodhub |
| MONGODB_PASSWORD | MongoDB password | foodhub123 |
| REDIS_HOST | Redis host | localhost |
| REDIS_PORT | Redis port | 6379 |
| EUREKA_SERVER_URL | Eureka server URL | http://localhost:8761/eureka/ |
| JWT_SECRET | JWT secret key | (see application.yml) |
| CORS_ALLOWED_ORIGINS | Allowed CORS origins | http://localhost:5173,http://localhost:3000 |
| FILE_UPLOAD_DIR | File upload directory | uploads |

## Caching

The service uses Redis for caching:

- Restaurant list (TTL: 10 minutes)
- Active restaurants (TTL: 10 minutes)
- Categories by restaurant (TTL: 10 minutes)
- Menu items by restaurant (TTL: 10 minutes)
- Menu items by category (TTL: 10 minutes)

Cache is automatically invalidated on create/update/delete operations.

## Security

- JWT-based authentication
- Role-based access control (RBAC)
- Public endpoints for browsing restaurants and menus
- Protected endpoints for management operations
- CORS configuration for frontend integration
- File upload validation (size, type)

## Logging

Logs are written to:
- Console (stdout)
- File: `logs/restaurant-service.log`

Log levels can be configured in `application.yml`.

## Development

### Running tests

```bash
mvn test
```

### Building without tests

```bash
mvn clean install -DskipTests
```

### Hot reload (Spring DevTools)

Add Spring DevTools dependency and run:

```bash
mvn spring-boot:run
```

## Troubleshooting

### MongoDB connection issues

Ensure MongoDB is running:

```bash
docker run -d -p 27017:27017 --name mongodb \
  -e MONGO_INITDB_ROOT_USERNAME=foodhub \
  -e MONGO_INITDB_ROOT_PASSWORD=foodhub123 \
  mongo:7.0
```

### Redis connection issues

Ensure Redis is running:

```bash
docker run -d -p 6379:6379 --name redis redis:7-alpine
```

### Eureka registration issues

Ensure Eureka Server is running on port 8761.

## Contributing

1. Create a feature branch
2. Make your changes
3. Add tests
4. Submit a pull request

## License

Copyright © 2024 FoodHub 360. All rights reserved.

