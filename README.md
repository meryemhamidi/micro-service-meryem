# 🏦 Bank Account Service - Spring Boot

## 📋 Table des Matières

- [📖 À Propos du Projet](#-à-propos-du-projet)
- [🏗️ Architecture du Système](#️-architecture-du-système)
- [🔧 Technologies Utilisées](#-technologies-utilisées)
- [📂 Structure du Projet](#-structure-du-projet)
- [🚀 Démarrage Rapide](#-démarrage-rapide)
- [⚙️ Configuration](#️-configuration)
- [📡 API Endpoints](#-api-endpoints)
- [📚 Ressources Pédagogiques](#-ressources-pédagogiques)
- [👤 Auteur](#-auteur)

---

## 📖 À Propos du Projet

Service académique de **gestion de comptes bancaires** réalisé avec **Spring Boot**. Il expose des API REST pour créer, consulter, mettre à jour et supprimer des comptes, tout en persistant les données dans une base **H2 en mémoire**.

### Fonctionnalités Principales

- 📜 **Exposition REST** : CRUD complet sur les comptes bancaires (`/api/bankAccounts`)
- 🗂️ **Types de compte** : `CURRENT_ACCOUNT` et `SAVING_ACCOUNT`
- 🧰 **Mapping DTO** : transformation entité → DTO de réponse
- 🧪 **Bootstrap de données** : 10 comptes générés au démarrage
- 🔍 **Spring Data REST** : recherche par type (`/byType`)

### Objectifs Pédagogiques

Projet destiné au cours **J2EE** pour pratiquer :

- ✅ Spring Boot & Spring Data JPA  
- ✅ Exposition d’API RESTful  
- ✅ DTO mapping & couche service  
- ✅ Configuration H2 & outils développeur (H2 console, OpenAPI)

---

## 🏗️ Architecture du Système

```text
┌───────────────────────────────────────────────┐
│                CLIENT (HTTP)                  │
│   React / Postman / cURL / Swagger UI         │
└───────────────────────┬───────────────────────┘
                        │ REST
                ┌───────▼────────┐
                │  Controller    │  /api/bankAccounts
                └───────┬────────┘
                        │ Service (validation + DTO)
                ┌───────▼────────┐
                │  AccountService│
                └───────┬────────┘
                        │ Repository (Spring Data JPA)
                ┌───────▼────────┐
                │ BankAccountRepo│
                └───────┬────────┘
                        │ JPA/Hibernate
                ┌───────▼────────┐
                │     H2 DB      │
                └────────────────┘
```

### Flux de Données

```text
Client → Controller → Service → Repository → H2 DB
               ↑ DTO mapping / validation
```

---

## 🔧 Technologies Utilisées

| Technologie | Version | Description |
| ----------- | ------- | ----------- |
| **Java** | 21 | Langage principal |
| **Spring Boot** | 3.2.0 | Framework applicatif |
| **Spring Data JPA** | - | Accès aux données |
| **Spring Data REST** | - | Exposition auto des endpoints repo |
| **Springdoc OpenAPI** | 2.5.0 | Documentation Swagger UI |
| **H2 Database** | Runtime | Base en mémoire |
| **Lombok** | 1.18.30 | Réduction du boilerplate |

---

## 📂 Structure du Projet

```text
micro-service-meryem/
│
├── src/
│   ├── main/java/ma/emsi/hamidi/
│   │   ├── BankAccountServiceApplication.java      # Point d’entrée
│   │   ├── dto/
│   │   │   ├── BankAccountRequestDTO.java          # DTO d’entrée
│   │   │   └── BankAccountResponseDTO.java         # DTO de sortie
│   │   ├── entities/
│   │   │   ├── BankAccount.java                    # Entité JPA
│   │   │   └── AccountProjection.java              # Projection REST
│   │   ├── enums/
│   │   │   └── AccountType.java                    # Types de compte
│   │   ├── mappers/
│   │   │   └── AccountMappers.java                 # Entité → DTO
│   │   ├── repositories/
│   │   │   └── BankAccountRepository.java          # Spring Data JPA
│   │   ├── service/
│   │   │   ├── AccountService.java                 # Contrat service
│   │   │   └── AccountServiceImpl.java             # Implémentation
│   │   └── web/
│   │       └── AccountRestController.java          # API REST
│   └── test/java/ma/emsi/hamidi/
│       └── BankAccountServiceApplicationTests.java
│
├── src/main/resources/application.properties       # Config H2 & port
├── pom.xml                                         # Dépendances Maven
└── README.md
```

---

## 🚀 Démarrage Rapide

### Prérequis

| Outil | Version | Vérification |
| ----- | ------- | ------------ |
| **Java JDK** | 21+ | `java -version` |
| **Maven** | 3.8+ | `mvn -version` |

### Étape 1 : Build & Run

```bash
mvn clean package
mvn spring-boot:run
```

### Étape 2 : Tester l’Application

| Action | URL/Commande | Description |
| ------ | ------------ | ----------- |
| **Swagger UI** | http://localhost:8081/swagger-ui/index.html | Documentation interactive |
| **Lister les comptes** | `curl http://localhost:8081/api/bankAccounts` | GET |
| **Créer un compte** | `curl -X POST http://localhost:8081/api/bankAccounts -H "Content-Type: application/json" -d "{\"balance\":12000,\"currency\":\"MAD\",\"type\":\"CURRENT_ACCOUNT\"}"` | POST |
| **Consulter un compte** | `curl http://localhost:8081/api/bankAccounts/{id}` | GET by id |
| **Mettre à jour** | `curl -X PUT http://localhost:8081/api/bankAccounts/{id} -H "Content-Type: application/json" -d "{\"balance\":15000}"` | PUT |
| **Supprimer** | `curl -X DELETE http://localhost:8081/api/bankAccounts/{id}` | DELETE |

---

## ⚙️ Configuration

### Spring (application.properties)

```properties
spring.datasource.url=jdbc:h2:mem:account-db
spring.h2.console.enabled=true
server.port=8081
```

Points utiles :
- **Console H2** : http://localhost:8081/h2-console (JDBC URL : `jdbc:h2:mem:account-db`)
- **OpenAPI** : `/v3/api-docs` et `/swagger-ui/index.html`

---

## 📡 API Endpoints

### REST Controller

| Méthode | Endpoint | Description | Corps/Paramètres |
| ------- | -------- | ----------- | ---------------- |
| `GET` | `/api/bankAccounts` | Lister tous les comptes | - |
| `GET` | `/api/bankAccounts/{id}` | Détails d’un compte | `id` (path) |
| `POST` | `/api/bankAccounts` | Créer un compte | `balance`, `currency`, `type` |
| `PUT` | `/api/bankAccounts/{id}` | Mettre à jour un compte | `balance?`, `currency?`, `type?`, `createdAt?` |
| `DELETE` | `/api/bankAccounts/{id}` | Supprimer un compte | `id` (path) |

### Spring Data REST (Repository)

| Méthode | Endpoint | Description |
| ------- | -------- | ----------- |
| `GET` | `/bankAccountRepositories/search/byType?t=SAVING_ACCOUNT` | Recherche par type |

### Format des Données

```json
{
  "id": "uuid",
  "createdAt": "2024-01-01T10:00:00.000+00:00",
  "balance": 12000.0,
  "currency": "MAD",
  "type": "CURRENT_ACCOUNT"
}
```

---

## 📚 Ressources Pédagogiques

| Ressource | Lien |
| --------- | ---- |
| Spring Boot | https://spring.io/projects/spring-boot |
| Spring Data JPA | https://spring.io/projects/spring-data-jpa |
| Springdoc OpenAPI | https://springdoc.org/ |
| H2 Database | https://www.h2database.com/ |

Concepts clés : API REST, DTO mapping, JPA/Hibernate, H2 en mémoire, documentation Swagger.

---

## 👤 Auteur

<div align="center"> 

**Meryem HAMIDI**  
Étudiante en 5ème année Ingénierie Informatique et Réseaux (5IIR)  
École Marocaine des Sciences de l'Ingénieur (EMSI)  

[![GitHub](https://img.shields.io/badge/GitHub-MeryemHamidi-181717?style=for-the-badge&logo=github)](https://github.com/MeryemHamidi)

</div>
