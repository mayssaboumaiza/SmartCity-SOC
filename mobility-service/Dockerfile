# Étape 1 : image Java officielle
FROM eclipse-temurin:17-jdk-alpine

# Étape 2 : répertoire de travail
WORKDIR /app

# Étape 3 : copier le jar compilé
COPY target/mobility-service-1.0.0.jar app.jar

# Étape 4 : exposer le port
EXPOSE 8080

# Étape 5 : lancer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]
