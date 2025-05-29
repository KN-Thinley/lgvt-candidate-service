# # Use official lightweight JDK 21 base image
# FROM eclipse-temurin:21-jdk-alpine

# # Set the working directory inside the container
# WORKDIR /app

# # Copy the built JAR file into the container
# # This line assumes the JAR is in ./target/ relative to the Dockerfile
# COPY /app/target/candidate-service-0.0.1-SNAPSHOT.jar app.jar

# # Expose the application's port (8081)
# EXPOSE 8081

# # Run the application
# ENTRYPOINT ["java", "-jar", "app.jar"]

# Multi-stage build
# Stage 1: Build the application
FROM eclipse-temurin:21-jdk-alpine AS builder

WORKDIR /app
COPY pom.xml .
COPY src ./src

# Build the application
RUN apk add --no-cache maven
RUN mvn clean package -DskipTests

# Stage 2: Create the runtime image
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Copy only the JAR file from the builder stage
COPY --from=builder /app/target/candidate-service-0.0.1-SNAPSHOT.jar app.jar

# Expose the application's port
EXPOSE 8081

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]