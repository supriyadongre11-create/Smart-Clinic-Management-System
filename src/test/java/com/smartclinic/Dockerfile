
# Use Java 17 runtime
FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Copy Maven wrapper and project files
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

# Make Maven wrapper executable
RUN chmod +x mvnw

# Download dependencies
RUN ./mvnw dependency:go-offline -B

# Copy application source code
COPY src ./src

# Build Spring Boot application
RUN ./mvnw clean package -DskipTests

# Expose application port
EXPOSE 8080

# Run application
ENTRYPOINT ["java", "-jar", "target/smart-clinic-0.0.1-SNAPSHOT.jar"]
