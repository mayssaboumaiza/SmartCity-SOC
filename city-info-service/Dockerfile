# Utiliser OpenJDK 17
FROM eclipse-temurin:17-jdk-alpine

# Créer un répertoire pour l'application
WORKDIR /city-info-service

# Copier le jar compilé
COPY target/city-info-service-1.0-SNAPSHOT.jar app.jar

# Exposer le port 8080
EXPOSE 8080

# Commande pour démarrer l'application
ENTRYPOINT ["java","-jar","app.jar"]
