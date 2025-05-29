# Use official lightweight JDK 21 base image
FROM eclipse-temurin:21-jdk-alpine

# Expose the application's port (8081)
EXPOSE 8081

# Copy the built JAR file into the container
# This line assumes the JAR is in ./target/ relative to the Dockerfile
COPY ./target/candidate-service-0.0.1-SNAPSHOT.jar /usr/app/app.jar

# Set the working directory inside the container
WORKDIR /usr/app

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]

# # Use official lightweight JDK 21 base image
# FROM eclipse-temurin:21-jdk-alpine

# # Expose the application's port (8081)
# EXPOSE 8081

# # Copy the built JAR file into the container
# COPY ./build/libs/candidate-service-0.0.1-SNAPSHOT.jar /usr/app
# # Set the working directory inside the container
# WORKDIR /usr/app

# # Run the application
# ENTRYPOINT ["java", "-jar", "candidate-service-0.0.1-SNAPSHOT.jar"]

# # Stage 1: Build the app
# FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
# WORKDIR /app
# COPY . .
# RUN mvn clean package -DskipTests

# # Stage 2: Run the app
# FROM eclipse-temurin:21-jdk-alpine
# WORKDIR /app
# COPY --from=build /app/target/candidate-service-0.0.1-SNAPSHOT.jar app.jar
# EXPOSE 8081
# ENTRYPOINT ["java", "-jar", "app.jar"]
