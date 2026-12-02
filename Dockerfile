ARG SERVICE=orderservice

FROM maven:3.9-eclipse-temurin-25 AS build
ARG SERVICE=orderservice
WORKDIR /workspace

COPY . .
RUN test -f "${SERVICE}/pom.xml" \
    && test -d "${SERVICE}/src" \
    || (echo "SERVICE must name a folder containing pom.xml and src" && exit 1)

WORKDIR /workspace/${SERVICE}
RUN mvn -B dependency:go-offline \
    && mvn -B clean package -DskipTests

FROM eclipse-temurin:25-jre
ARG SERVICE=orderservice
WORKDIR /app

# Container-to-container defaults. These can still be overridden at runtime.
ENV SPRING_CONFIG_IMPORT=optional:configserver:http://configserver:8888 \
    EUREKA_SERVER_URL=http://eurekaserver:8761/eureka/

COPY --from=build /workspace/${SERVICE}/target/*.jar /app/app.jar

EXPOSE 8080 8081 8082 8761 8888
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
