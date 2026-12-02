
# Build stage
FROM maven:3.9-eclipse-temurin-25.0.5.1_2 AS build

ARG SERVICE
WORKDIR /app

COPY ${SERVICE}/pom.xml .
RUN mvn -q dependency:go-offline

COPY ${SERVICE}/src ./src
RUN mvn -q clean package -DskipTests

# Run stage
FROM eclipse-temurin:25.0.5.1_2-jre

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
