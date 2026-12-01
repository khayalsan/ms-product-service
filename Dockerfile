# Use official OpenJDK 17 image
FROM eclipse-temurin:17

# Set working directory
WORKDIR /app

# Copy built jar into container
COPY build/libs/ms-product-service-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 12345

# Run the jar
CMD ["java", "-jar", "app.jar"]