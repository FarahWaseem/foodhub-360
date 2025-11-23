# Multi-stage build for optimized image size
# Stage 1: Build stage
FROM maven:3.9-eclipse-temurin-21 AS build

# Set Maven options for better performance and reliability
ENV MAVEN_OPTS="-XX:+TieredCompilation -XX:TieredStopAtLevel=1 -Dmaven.artifact.threads=8"

WORKDIR /app

# Create Maven settings with faster mirrors and timeout configuration
RUN mkdir -p /root/.m2 && \
    echo '<?xml version="1.0" encoding="UTF-8"?>' > /root/.m2/settings.xml && \
    echo '<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0"' >> /root/.m2/settings.xml && \
    echo '          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"' >> /root/.m2/settings.xml && \
    echo '          xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.0.0 http://maven.apache.org/xsd/settings-1.0.0.xsd">' >> /root/.m2/settings.xml && \
    echo '  <mirrors>' >> /root/.m2/settings.xml && \
    echo '    <mirror>' >> /root/.m2/settings.xml && \
    echo '      <id>maven-default-http-blocker</id>' >> /root/.m2/settings.xml && \
    echo '      <mirrorOf>external:dummy:*</mirrorOf>' >> /root/.m2/settings.xml && \
    echo '      <name>Pseudo repository to mirror external repositories initially using HTTP.</name>' >> /root/.m2/settings.xml && \
    echo '      <url>http://0.0.0.0/</url>' >> /root/.m2/settings.xml && \
    echo '      <blocked>false</blocked>' >> /root/.m2/settings.xml && \
    echo '    </mirror>' >> /root/.m2/settings.xml && \
    echo '  </mirrors>' >> /root/.m2/settings.xml && \
    echo '</settings>' >> /root/.m2/settings.xml

# Copy parent pom.xml first (required for dependency resolution)
COPY pom.xml ./pom.xml

# Copy service pom.xml
COPY customer-service/pom.xml ./customer-service/pom.xml

# Copy source code (moved earlier to avoid dependency:go-offline issues)
COPY customer-service/src ./customer-service/src

# Build the application (this will download dependencies as needed)
WORKDIR /app/customer-service
RUN mvn clean package -DskipTests -B -e

# Stage 2: Runtime stage
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Install curl for health checks
RUN apk add --no-cache curl

# Create non-root user for security
RUN addgroup -S spring && adduser -S spring -G spring

# Copy all JARs from build stage, then select the main one dynamically
# This approach works with any JAR name (SNAPSHOT, versioned, etc.)
COPY --from=build /app/customer-service/target/*.jar /tmp/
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

# Expose ports (REST API and gRPC)
EXPOSE 8081 9090

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=60s --retries=3 \
    CMD curl -f http://localhost:8081/actuator/health || exit 1

# Run the application with dynamic JAR name and Java options
ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar app.jar"]

