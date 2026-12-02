FROM maven:3.9-eclipse-temurin-25 AS build

ARG SERVICE=orderservice
WORKDIR /workspace
COPY . .

RUN test -f "$SERVICE/pom.xml" \
    && test -d "$SERVICE/src" \
    || (echo "SERVICE must name a folder containing pom.xml and src" && exit 1)

WORKDIR /workspace/${SERVICE}
RUN mvn -q dependency:go-offline \
    && mvn -q clean package -DskipTests

FROM eclipse-temurin:25-jre

ARG SERVICE=orderservice
WORKDIR /app
COPY --from=build /workspace/${SERVICE}/target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]