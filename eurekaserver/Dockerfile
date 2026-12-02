
#
# Build stage
#
FROM eclipse-temurin:25-jdk AS build

WORKDIR /app

COPY . .

RUN chmod +x mvnw
RUN ./mvnw clean install -DskipTests

#
# Package stage
#
FROM eclipse-temurin:25-jdk

WORKDIR /app

COPY --from=build /app/target/*.jar eurekaservice.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","eurekaservice.jar"]
