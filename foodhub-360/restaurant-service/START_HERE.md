# 🚀 Restaurant Service - START HERE

## Quick Links

### Documentation
- 📖 [README.md](README.md) - Complete documentation
- 🚀 [Quick Start Guide](../RESTAURANT_SERVICE_QUICK_START.md) - Get started in 5 minutes
- 📝 [Implementation Report](../RESTAURANT_SERVICE_IMPLEMENTATION.md) - Technical details
- 🇸🇦 [Arabic Guide](../دليل_تشغيل_Restaurant_Service.md) - دليل بالعربية

### APIs
- 🌐 **Swagger UI**: http://localhost:8083/api/restaurant/swagger-ui.html
- 📋 **API Docs**: http://localhost:8083/api/restaurant/v3/api-docs
- ❤️ **Health Check**: http://localhost:8083/api/restaurant/actuator/health

---

## 🎯 What is Restaurant Service?

A complete microservice for managing restaurants, menus, categories, menu items, and branches in the FoodHub 360 platform.

### Features
- ✅ Restaurant Management (CRUD)
- ✅ Menu Categories
- ✅ Menu Items with variants & add-ons
- ✅ Branch Management
- ✅ Image Upload
- ✅ Search & Filtering
- ✅ Caching with Redis
- ✅ Secured with JWT

---

## ⚡ Quick Start

### Option 1: Docker Compose (Fastest)

```bash
# From foodhub-360 directory
docker-compose up -d restaurant-service

# Verify
curl http://localhost:8083/api/restaurant/actuator/health
```

### Option 2: Local Development

```bash
# From restaurant-service directory

# Linux/Mac
./build-and-run.sh

# Windows
build-and-run.bat
```

### Option 3: Manual

```bash
# 1. Start dependencies
docker run -d -p 27017:27017 --name mongodb \
  -e MONGO_INITDB_ROOT_USERNAME=foodhub \
  -e MONGO_INITDB_ROOT_PASSWORD=foodhub123 \
  mongo:7.0

docker run -d -p 6379:6379 --name redis redis:7-alpine

# 2. Build and run
cd restaurant-service
mvn clean install
mvn spring-boot:run
```

---

## 🧪 Test It!

### 1. Health Check
```bash
curl http://localhost:8083/api/restaurant/actuator/health
```

### 2. Get All Restaurants
```bash
curl http://localhost:8083/api/restaurant/restaurants
```

### 3. Open Swagger UI
```
http://localhost:8083/api/restaurant/swagger-ui.html
```

---

## 📊 API Overview

### Restaurants
- `GET /restaurants` - List all restaurants
- `POST /restaurants` - Create restaurant
- `GET /restaurants/{id}` - Get restaurant details
- `PUT /restaurants/{id}` - Update restaurant
- More... (11 endpoints total)

### Categories
- `GET /categories/restaurant/{restaurantId}` - List categories
- `POST /categories` - Create category
- More... (7 endpoints total)

### Menu Items
- `GET /menu-items/restaurant/{restaurantId}` - List items
- `POST /menu-items` - Create menu item
- `GET /menu-items/{id}` - Get item details
- More... (14 endpoints total)

### Branches
- `GET /branches/restaurant/{restaurantId}` - List branches
- `POST /branches` - Create branch
- More... (8 endpoints total)

### File Upload
- `POST /uploads` - Upload image
- `GET /uploads/{fileName}` - View image
- `DELETE /uploads/{fileName}` - Delete image

**Total: 45 REST endpoints**

---

## 🔧 Configuration

### Default Ports
- Restaurant Service: `8083`
- MongoDB: `27017`
- Redis: `6379`
- Eureka Server: `8761`

### Environment Variables
```bash
MONGODB_HOST=localhost
MONGODB_PORT=27017
MONGODB_DATABASE=restaurant_db
MONGODB_USERNAME=foodhub
MONGODB_PASSWORD=foodhub123

REDIS_HOST=localhost
REDIS_PORT=6379

EUREKA_SERVER_URL=http://localhost:8761/eureka/

JWT_SECRET=your-secret-key
CORS_ALLOWED_ORIGINS=http://localhost:5173,http://localhost:3000

FILE_UPLOAD_DIR=uploads
```

---

## 🐛 Troubleshooting

### Port 8083 already in use?
```bash
# Windows
netstat -ano | findstr :8083
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8083
kill -9 <PID>
```

### MongoDB not running?
```bash
docker start mongodb
```

### Redis not running?
```bash
docker start redis
```

### Not registered in Eureka?
1. Check Eureka is running: http://localhost:8761
2. Wait 30-60 seconds for registration

---

## 📚 Learn More

- [Complete README](README.md) - Full documentation
- [Quick Start](../RESTAURANT_SERVICE_QUICK_START.md) - Detailed setup guide
- [Implementation Report](../RESTAURANT_SERVICE_IMPLEMENTATION.md) - Technical details
- [Phase 2.2 Completion](../PHASE_2.2_COMPLETION.md) - What was built
- [Arabic Guide](../دليل_تشغيل_Restaurant_Service.md) - دليل عربي

---

## 🎯 Next Steps

1. ✅ Service is running
2. ✅ Access Swagger UI
3. ✅ Create a test restaurant
4. ✅ Add categories and menu items
5. ✅ Upload images
6. ✅ Test search and filters

---

## 🆘 Need Help?

1. Check logs: `logs/restaurant-service.log`
2. Review Swagger UI: http://localhost:8083/api/restaurant/swagger-ui.html
3. Check dependencies (MongoDB, Redis, Eureka)
4. Read the documentation files

---

## ✨ Features at a Glance

```
✅ 45 REST API endpoints
✅ 4 Entity types (Restaurant, Category, MenuItem, Branch)
✅ CRUD operations for all entities
✅ Advanced search & filtering
✅ Image upload & management
✅ Redis caching
✅ JWT security
✅ Swagger documentation
✅ Docker support
✅ Production ready
```

---

**Status**: ✅ Production Ready  
**Port**: 8083  
**API Path**: `/api/restaurant`  
**Version**: 0.0.1-SNAPSHOT

**Happy Coding! 🚀🍕**

