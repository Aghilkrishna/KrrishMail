# Multi-stage build
FROM maven:3.8.1-openjdk-25 AS builder

WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code and build
COPY src ./src
RUN mvn clean package -DskipTests

# Runtime stage
FROM openjdk:25-jdk-slim

WORKDIR /app

# Copy JAR from builder
COPY --from=builder /app/target/krrish-mail-1.0.0.jar app.jar

# Create non-root user
RUN useradd -m -u 1000 appuser && \
    chown appuser:appuser /app
USER appuser

# Expose port
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD java -cp app.jar org.springframework.boot.loader.JarLauncher --server.port=8080

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]

