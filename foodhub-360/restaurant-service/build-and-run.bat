@echo off
REM Restaurant Service - Build and Run Script (Windows)

echo.
echo 🍕 FoodHub 360 - Restaurant Service
echo ====================================
echo.

REM Check if Maven is installed
where mvn >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Maven is not installed!
    echo Please install Maven 3.9+ and try again.
    exit /b 1
)

REM Check if Java is installed
where java >nul 2>nul
if %ERRORLEVEL% NEQ 0 (
    echo ❌ Java is not installed!
    echo Please install Java 21 and try again.
    exit /b 1
)

echo ✓ Maven found
echo ✓ Java found
echo.

REM Step 1: Clean and Build
echo Step 1/4: Building the project...
cd ..
call mvn clean install -DskipTests -pl restaurant-service -am

if %ERRORLEVEL% NEQ 0 (
    echo ❌ Build failed!
    exit /b 1
)

echo ✓ Build successful!
echo.

REM Step 2: Check MongoDB
echo Step 2/4: Checking MongoDB...
docker ps | findstr mongodb >nul
if %ERRORLEVEL% EQU 0 (
    echo ✓ MongoDB is running
) else (
    echo ⚠ MongoDB is not running. Starting MongoDB...
    docker run -d -p 27017:27017 --name mongodb -e MONGO_INITDB_ROOT_USERNAME=foodhub -e MONGO_INITDB_ROOT_PASSWORD=foodhub123 mongo:7.0
    
    if %ERRORLEVEL% NEQ 0 (
        echo ❌ Failed to start MongoDB
        exit /b 1
    )
    
    echo Waiting for MongoDB to be ready...
    timeout /t 5 /nobreak >nul
    echo ✓ MongoDB started
)
echo.

REM Step 3: Check Redis
echo Step 3/4: Checking Redis...
docker ps | findstr redis >nul
if %ERRORLEVEL% EQU 0 (
    echo ✓ Redis is running
) else (
    echo ⚠ Redis is not running. Starting Redis...
    docker run -d -p 6379:6379 --name redis redis:7-alpine
    
    if %ERRORLEVEL% NEQ 0 (
        echo ❌ Failed to start Redis
        exit /b 1
    )
    
    echo Waiting for Redis to be ready...
    timeout /t 3 /nobreak >nul
    echo ✓ Redis started
)
echo.

REM Step 4: Run the service
echo Step 4/4: Starting Restaurant Service...
echo.
echo Service will be available at:
echo   - Health Check: http://localhost:8083/api/restaurant/actuator/health
echo   - Swagger UI:   http://localhost:8083/api/restaurant/swagger-ui.html
echo   - API Docs:     http://localhost:8083/api/restaurant/v3/api-docs
echo.
echo Press Ctrl+C to stop the service
echo.

cd restaurant-service
call mvn spring-boot:run

