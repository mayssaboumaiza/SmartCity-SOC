# Étape 1 : construire l'application avec Maven
FROM maven:3.9.2-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Étape 2 : image runtime avec Java
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY --from=build /app/target/weather_service-0.0.1-SNAPSHOT.jar weather_service.jar

# Exposer les ports : 8080 pour REST (si utilisé), 9090 pour gRPC
EXPOSE 8080
EXPOSE 9090

# Commande pour démarrer l'application
ENTRYPOINT ["java", "-jar", "weather_service.jar"]
