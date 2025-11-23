# Multi-stage build for optimized image size
# Stage 1: Build stage
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copy parent pom.xml first (required for dependency resolution)
COPY pom.xml ./pom.xml

# Copy service pom.xml
COPY order-service/pom.xml ./order-service/pom.xml

# Download dependencies (this layer will be cached if pom.xml doesn't change)
WORKDIR /app/order-service
RUN mvn dependency:go-offline -B

# Copy source code
COPY order-service/src ./src

# Build the application
RUN mvn clean package -DskipTests

# Stage 2: Runtime stage
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Install curl for health checks
RUN apk add --no-cache curl

# Create non-root user for security
RUN addgroup -S spring && adduser -S spring -G spring

# Copy all JARs from build stage, then select the main one dynamically
# This approach works with any JAR name (SNAPSHOT, versioned, etc.)
COPY --from=build /app/order-service/target/*.jar /tmp/
RUN JAR_FILE=$(find /tmp -maxdepth 1 -name "*.jar" ! -name "*-sources.jar" ! -name "*-javadoc.jar" ! -name "*-original.jar" | head -n 1) && \
    if [ -z "$JAR_FILE" ]; then \
        echo "Error: Could not find main JAR file in /tmp/" && \
        ls -la /tmp/ && \
        exit 1; \
    fi && \
    mv "$JAR_FILE" /app/app.jar && \
    rm -f /tmp/*.jar && \
    chown spring:spring /app/app.jar && \
    echo "Successfully copied JAR: $(basename $JAR_FILE)"

USER spring:spring

# Expose port
EXPOSE 8083

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
    CMD curl -f http://localhost:8083/actuator/health || exit 1

# Run the application with dynamic JAR name and Java options
ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar app.jar"]

