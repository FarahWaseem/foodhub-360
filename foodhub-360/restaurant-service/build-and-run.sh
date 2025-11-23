#!/bin/bash

# Restaurant Service - Build and Run Script

echo "🍕 FoodHub 360 - Restaurant Service"
echo "===================================="
echo ""

# Colors
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo -e "${RED}❌ Maven is not installed!${NC}"
    echo "Please install Maven 3.9+ and try again."
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo -e "${RED}❌ Java is not installed!${NC}"
    echo "Please install Java 21 and try again."
    exit 1
fi

echo -e "${GREEN}✓ Maven found: $(mvn -version | head -n 1)${NC}"
echo -e "${GREEN}✓ Java found: $(java -version 2>&1 | head -n 1)${NC}"
echo ""

# Step 1: Clean and Build
echo -e "${YELLOW}Step 1/4: Building the project...${NC}"
cd ..
mvn clean install -DskipTests -pl restaurant-service -am

if [ $? -ne 0 ]; then
    echo -e "${RED}❌ Build failed!${NC}"
    exit 1
fi

echo -e "${GREEN}✓ Build successful!${NC}"
echo ""

# Step 2: Check MongoDB
echo -e "${YELLOW}Step 2/4: Checking MongoDB...${NC}"
if docker ps | grep -q mongodb; then
    echo -e "${GREEN}✓ MongoDB is running${NC}"
else
    echo -e "${YELLOW}⚠ MongoDB is not running. Starting MongoDB...${NC}"
    docker run -d -p 27017:27017 --name mongodb \
        -e MONGO_INITDB_ROOT_USERNAME=foodhub \
        -e MONGO_INITDB_ROOT_PASSWORD=foodhub123 \
        mongo:7.0
    
    if [ $? -ne 0 ]; then
        echo -e "${RED}❌ Failed to start MongoDB${NC}"
        exit 1
    fi
    
    echo "Waiting for MongoDB to be ready..."
    sleep 5
    echo -e "${GREEN}✓ MongoDB started${NC}"
fi
echo ""

# Step 3: Check Redis
echo -e "${YELLOW}Step 3/4: Checking Redis...${NC}"
if docker ps | grep -q redis; then
    echo -e "${GREEN}✓ Redis is running${NC}"
else
    echo -e "${YELLOW}⚠ Redis is not running. Starting Redis...${NC}"
    docker run -d -p 6379:6379 --name redis redis:7-alpine
    
    if [ $? -ne 0 ]; then
        echo -e "${RED}❌ Failed to start Redis${NC}"
        exit 1
    fi
    
    echo "Waiting for Redis to be ready..."
    sleep 3
    echo -e "${GREEN}✓ Redis started${NC}"
fi
echo ""

# Step 4: Run the service
echo -e "${YELLOW}Step 4/4: Starting Restaurant Service...${NC}"
echo ""
echo "Service will be available at:"
echo "  - Health Check: http://localhost:8083/api/restaurant/actuator/health"
echo "  - Swagger UI:   http://localhost:8083/api/restaurant/swagger-ui.html"
echo "  - API Docs:     http://localhost:8083/api/restaurant/v3/api-docs"
echo ""
echo "Press Ctrl+C to stop the service"
echo ""

cd restaurant-service
mvn spring-boot:run

