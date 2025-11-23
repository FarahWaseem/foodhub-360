# Restaurant Service - Quick Start Guide

## 🚀 Getting Started in 5 Minutes

This guide will help you quickly set up and test the Restaurant Service.

## Prerequisites

Make sure you have:
- Java 21 installed
- Maven 3.9+ installed
- MongoDB running (or use Docker)
- Redis running (or use Docker)

## Option 1: Quick Start with Docker Compose (Recommended)

### Step 1: Navigate to project root

```bash
cd foodhub-360
```

### Step 2: Build and run all services

```bash
docker-compose up -d
```

This will start:
- MongoDB
- Redis
- Eureka Server
- Customer Service
- Order Service
- **Restaurant Service**

### Step 3: Verify Restaurant Service is running

```bash
curl http://localhost:8083/api/restaurant/actuator/health
```

Expected response:
```json
{
  "status": "UP"
}
```

### Step 4: Access Swagger UI

Open your browser and go to:
```
http://localhost:8083/api/restaurant/swagger-ui.html
```

## Option 2: Run Locally (Development)

### Step 1: Start dependencies

#### MongoDB:
```bash
docker run -d -p 27017:27017 --name mongodb \
  -e MONGO_INITDB_ROOT_USERNAME=foodhub \
  -e MONGO_INITDB_ROOT_PASSWORD=foodhub123 \
  mongo:7.0
```

#### Redis:
```bash
docker run -d -p 6379:6379 --name redis redis:7-alpine
```

#### Eureka Server:
```bash
cd eureka-server
mvn spring-boot:run
```

### Step 2: Run Restaurant Service

```bash
cd restaurant-service
mvn spring-boot:run
```

### Step 3: Verify it's running

```bash
curl http://localhost:8083/api/restaurant/actuator/health
```

## Testing the API

### 1. Create a Restaurant

```bash
curl -X POST http://localhost:8083/api/restaurant/restaurants \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Pizza Paradise",
    "description": "Best pizza in town!",
    "ownerId": "owner123",
    "cuisineTypes": ["Italian", "Pizza"],
    "phoneNumber": "+1234567890",
    "email": "info@pizzaparadise.com",
    "address": {
      "street": "123 Main St",
      "city": "New York",
      "state": "NY",
      "zipCode": "10001",
      "country": "USA",
      "latitude": 40.7128,
      "longitude": -74.0060
    },
    "operatingHours": {
      "monday": {"isOpen": true, "openTime": "09:00", "closeTime": "22:00"},
      "tuesday": {"isOpen": true, "openTime": "09:00", "closeTime": "22:00"},
      "wednesday": {"isOpen": true, "openTime": "09:00", "closeTime": "22:00"},
      "thursday": {"isOpen": true, "openTime": "09:00", "closeTime": "22:00"},
      "friday": {"isOpen": true, "openTime": "09:00", "closeTime": "23:00"},
      "saturday": {"isOpen": true, "openTime": "10:00", "closeTime": "23:00"},
      "sunday": {"isOpen": true, "openTime": "10:00", "closeTime": "21:00"}
    },
    "minimumOrder": 10.0,
    "deliveryFee": 2.5,
    "estimatedDeliveryTime": 30,
    "acceptsOnlinePayment": true,
    "acceptsCashOnDelivery": true,
    "tags": ["Fast Delivery", "Family Friendly"]
  }'
```

**Response**: You'll get the created restaurant with an ID.

### 2. Create a Category

Replace `{restaurantId}` with the ID from step 1:

```bash
curl -X POST http://localhost:8083/api/restaurant/categories \
  -H "Content-Type: application/json" \
  -d '{
    "restaurantId": "{restaurantId}",
    "name": "Pizzas",
    "description": "Delicious hand-tossed pizzas",
    "displayOrder": 1
  }'
```

### 3. Create a Menu Item

Replace `{restaurantId}` and `{categoryId}`:

```bash
curl -X POST http://localhost:8083/api/restaurant/menu-items \
  -H "Content-Type: application/json" \
  -d '{
    "restaurantId": "{restaurantId}",
    "categoryId": "{categoryId}",
    "name": "Margherita Pizza",
    "description": "Classic pizza with tomato, mozzarella, and basil",
    "price": 12.99,
    "isVegetarian": true,
    "preparationTime": 15,
    "variants": [
      {"id": "v1", "name": "Small", "price": 12.99, "isAvailable": true},
      {"id": "v2", "name": "Medium", "price": 15.99, "isAvailable": true},
      {"id": "v3", "name": "Large", "price": 18.99, "isAvailable": true}
    ],
    "addOns": [
      {"id": "a1", "name": "Extra Cheese", "price": 2.0, "isAvailable": true},
      {"id": "a2", "name": "Olives", "price": 1.5, "isAvailable": true}
    ]
  }'
```

### 4. Get All Restaurants

```bash
curl http://localhost:8083/api/restaurant/restaurants
```

### 5. Search Restaurants

```bash
curl "http://localhost:8083/api/restaurant/restaurants/search?name=pizza"
```

### 6. Get Menu Items by Restaurant

```bash
curl http://localhost:8083/api/restaurant/menu-items/restaurant/{restaurantId}/available
```

### 7. Upload an Image

```bash
curl -X POST http://localhost:8083/api/restaurant/uploads \
  -F "file=@/path/to/your/image.jpg"
```

**Response**:
```json
{
  "fileName": "uuid-generated-name.jpg",
  "fileUrl": "/api/restaurant/uploads/uuid-generated-name.jpg",
  "message": "File uploaded successfully"
}
```

Then update your restaurant with the image URL:

```bash
curl -X PUT http://localhost:8083/api/restaurant/restaurants/{restaurantId} \
  -H "Content-Type: application/json" \
  -d '{
    ...other fields...,
    "logoUrl": "/api/restaurant/uploads/uuid-generated-name.jpg"
  }'
```

## Common Operations

### Filter by Cuisine

```bash
curl "http://localhost:8083/api/restaurant/restaurants/cuisine?cuisineTypes=Italian,Pizza"
```

### Get Restaurants by City

```bash
curl http://localhost:8083/api/restaurant/restaurants/city/New%20York
```

### Get Vegetarian Items

```bash
curl http://localhost:8083/api/restaurant/menu-items/restaurant/{restaurantId}/vegetarian
```

### Filter by Price Range

```bash
curl "http://localhost:8083/api/restaurant/menu-items/restaurant/{restaurantId}/price-range?minPrice=10&maxPrice=20"
```

### Toggle Restaurant Status

```bash
curl -X PATCH http://localhost:8083/api/restaurant/restaurants/{restaurantId}/toggle-status
```

## Testing with Swagger UI

The easiest way to test the API is through Swagger UI:

1. Open browser: `http://localhost:8083/api/restaurant/swagger-ui.html`
2. Expand any endpoint
3. Click "Try it out"
4. Fill in the parameters
5. Click "Execute"

You can see:
- Request/Response details
- Status codes
- Response body

## Monitoring

### Health Check
```bash
curl http://localhost:8083/api/restaurant/actuator/health
```

### Metrics
```bash
curl http://localhost:8083/api/restaurant/actuator/metrics
```

### Info
```bash
curl http://localhost:8083/api/restaurant/actuator/info
```

## Stopping Services

### Docker Compose
```bash
docker-compose down
```

### Local Development
Press `Ctrl+C` in each terminal running a service.

## Troubleshooting

### Port Already in Use

If port 8083 is already in use:

```bash
# Find the process
lsof -i :8083  # Mac/Linux
netstat -ano | findstr :8083  # Windows

# Kill the process
kill -9 <PID>  # Mac/Linux
taskkill /PID <PID> /F  # Windows
```

### MongoDB Connection Failed

Ensure MongoDB is running:
```bash
docker ps | grep mongodb
```

If not running, start it:
```bash
docker start mongodb
```

### Redis Connection Failed

Ensure Redis is running:
```bash
docker ps | grep redis
```

If not running, start it:
```bash
docker start redis
```

### Service Not Registered in Eureka

1. Check Eureka Server is running on port 8761
2. Open Eureka Dashboard: `http://localhost:8761`
3. Look for "RESTAURANT-SERVICE" in the registered instances
4. Wait 30-60 seconds for registration to complete

## Next Steps

1. ✅ Service is running!
2. Create your first restaurant
3. Add categories and menu items
4. Upload images
5. Test search and filter endpoints
6. Integrate with frontend
7. Add more restaurants and expand the menu

## Useful Links

- **Swagger UI**: http://localhost:8083/api/restaurant/swagger-ui.html
- **API Docs**: http://localhost:8083/api/restaurant/v3/api-docs
- **Health**: http://localhost:8083/api/restaurant/actuator/health
- **Eureka Dashboard**: http://localhost:8761

## Support

For issues or questions:
1. Check the logs: `logs/restaurant-service.log`
2. Review the README.md for detailed documentation
3. Check RESTAURANT_SERVICE_IMPLEMENTATION.md for technical details

## Sample Data Script

Want to populate with sample data? Create a script:

```bash
#!/bin/bash

# Create Restaurant
RESTAURANT_ID=$(curl -X POST http://localhost:8083/api/restaurant/restaurants \
  -H "Content-Type: application/json" \
  -d '{"name": "Test Restaurant", ...}' | jq -r '.id')

# Create Category
CATEGORY_ID=$(curl -X POST http://localhost:8083/api/restaurant/categories \
  -H "Content-Type: application/json" \
  -d "{\"restaurantId\": \"$RESTAURANT_ID\", \"name\": \"Main Dishes\"}" | jq -r '.id')

# Create Menu Items
for i in {1..5}; do
  curl -X POST http://localhost:8083/api/restaurant/menu-items \
    -H "Content-Type: application/json" \
    -d "{\"restaurantId\": \"$RESTAURANT_ID\", \"categoryId\": \"$CATEGORY_ID\", \"name\": \"Item $i\", \"price\": $((10 + i))}"
done

echo "Sample data created!"
```

---

**Happy Coding! 🚀🍕**

