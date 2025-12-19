package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

// L'annotation clé pour démarrer Spring Boot
@SpringBootApplication
@EntityScan("org.example.entities")
public class MobilityServiceApplication {

    public static void main(String[] args) {
        // L'appel clé pour lancer le conteneur Spring
        SpringApplication.run(MobilityServiceApplication.class, args);
    }
}