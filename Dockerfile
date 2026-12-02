# ---------- Build stage ----------
FROM maven:3.9-eclipse-temurin-25 AS build

# Which module to build: configserver, eurekaserver, productservice, orderservice, gatewayservice
ARG SERVICE
WORKDIR /app

# Cache dependencies (re-runs only when the pom changes)
COPY ${SERVICE}/pom.xml .
RUN mvn -q dependency:go-offline

# Build the jar
COPY ${SERVICE}/src ./src
RUN mvn -q clean package -DskipTests

# ---------- Run stage ----------
FROM eclipse-temurin:25-jre

WORKDIR /app

# Run as a non-root user
RUN useradd --system --no-create-home appuser
COPY --from=build /app/target/*.jar app.jar
RUN chown appuser:appuser app.jar
USER appuser

# Size the heap from the container's memory limit.
# render.yaml / docker-compose can override this with JAVA_TOOL_OPTIONS.
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=70 -XX:+UseSerialGC"

# Informational only; the real port comes from PORT / server.port
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]