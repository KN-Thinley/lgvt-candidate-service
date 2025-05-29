# Use official lightweight JDK 21 base image
FROM eclipse-temurin:21-jdk-alpine

# Set the working directory inside the container
WORKDIR /app

# Copy the built JAR file into the container
COPY target/candidate-service-0.0.1-SNAPSHOT.jar app.jar

# Expose the application's port (8081)
EXPOSE 8081

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
