# SmartCity-SOC – Microservices Architecture

## 📌 Description du projet
Ce projet est une implémentation d’une **Smart City** basée sur une **architecture microservices**, réalisée dans le cadre d’un projet **SOC**.  
Chaque service est indépendant, connecté à sa propre base de données **MySQL**, conteneurisé avec **Docker**, et exposé via différents protocoles de communication.

Une **API Gateway** a été mise en place comme point d’entrée unique pour l’ensemble des services.

---

## 🏗️ Architecture globale

- Architecture **Microservices**
- API Gateway comme point d’entrée
- Bases de données **MySQL** séparées par service
- Conteneurisation avec **Docker**
- Tests via **Postman**, **SoapUI**, **Swagger**, **gRPC Client**

---

## 🔌 Services implémentés

### 1️⃣ Mobility Service (REST)
**Rôle :** Gestion de la mobilité urbaine (lignes, arrêts, horaires, statuts)

- Protocole : REST
- Documentation : Swagger
- Base de données : MySQL
- Port : 8082

📄 Endpoints principaux :
- `/api/lines`
- `/api/stops`
- `/api/schedules`
- `/api/statuses`

📚 Swagger UI :
http://localhost:8080/swagger-ui/index.html](http://localhost:8082/swagger-ui/index.html#/service-status-controller/getStatusById )


🧪 Tests :
- Postman (GET, POST, PUT, DELETE)
-Swagger-ui
---

### 2️⃣ Bank Service (SOAP)
**Rôle :** Gestion bancaire (clients, comptes)

- Protocole : SOAP (Spring-WS)
- Documentation : WSDL
- Base de données : MySQL

📄 WSDL :
[http://localhost:8083/ws/bank.wsdl](http://localhost:8083/ws/bank.wsdl )



🧪 Tests :
- SoapUI
- Postman (requêtes SOAP en XML)

Fonctionnalités :
- Ajouter un client
- Ajouter un compte bancaire

---

### 3️⃣ CityData Service (GraphQL)
**Rôle :** Gestion des données urbaines (places, events, announcements, services publics)

- Protocole : GraphQL
- Documentation : `schema.graphql`
- Base de données : MySQL
- Endpoint :
chrome-extension://flnheeellpciglgpaodhkhmapeljopja/altair-app/index.html


🧪 Tests :
- Postman (Queries & Mutations)
POST http://localhost:9080/graphql   en utilisant l'extension altair graphql client 
Fonctionnalités :
- Queries : places, events, announcements, publicServices
- Mutations : create / update entities

---

### 4️⃣ Weather & Air Quality Service (gRPC)
**Rôle :** Données météorologiques et qualité de l’air

- Protocole : gRPC
- Documentation : fichiers `.proto`
- Ports :
  - Local : 8081
  - Docker : 9091

🧪 Tests :
- Postman gRPC Client

Services gRPC :
- WeatherService
- AirQualityService
- AlertService
- CompareService

---

## 🌐 API Gateway
L’API Gateway agit comme **point d’entrée unique** vers tous les microservices.  
Elle permet :
- Centralisation des appels
- Routage vers les services
- Simplification de l’accès client

---

## 🐳 Docker & Déploiement

### Build et lancement des services
```bash
docker compose build
docker compose up -d
Vérification des logs
docker compose logs -f

🧪 Outils de test utilisés
Postman (REST, SOAP, GraphQL, gRPC)

Swagger UI

SoapUI

gRPC Client

Docker Desktop

🛠️ Technologies utilisées
Java / Spring Boot/

REST / SOAP / GraphQL / gRPC

MySQL

Docker / Docker Compose

Swagger

Postman

SoapUI

👩‍💻 Réalisé par
Mayssa Boumaiza
Projet SOC – Smart City Microservices



