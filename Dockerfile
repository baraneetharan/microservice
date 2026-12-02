ARG SERVICE

FROM maven:3.9-eclipse-temurin-25 AS build
ARG SERVICE
WORKDIR /workspace

COPY ${SERVICE}/pom.xml ${SERVICE}/pom.xml
RUN mvn -B -f ${SERVICE}/pom.xml dependency:go-offline

COPY ${SERVICE}/src ${SERVICE}/src
RUN mvn -B -f ${SERVICE}/pom.xml clean package -DskipTests

FROM eclipse-temurin:25-jre
ARG SERVICE
WORKDIR /app

COPY --from=build /workspace/${SERVICE}/target/*.jar /app/app.jar

EXPOSE 8080 8081 8082 8761 8888
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
