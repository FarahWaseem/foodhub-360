FROM openjdk:21-jdk-slim

WORKDIR /app

# Copy Maven wrapper and pom.xml
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Make mvnw executable
RUN chmod +x ./mvnw

# Download dependencies
RUN ./mvnw dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application
RUN ./mvnw clean package -DskipTests

# Expose ports (REST API and gRPC)
EXPOSE 8081 9090

# Run the application
ENTRYPOINT ["java", "-jar", "target/customer-service-0.0.1-SNAPSHOT.jar"]

