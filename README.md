# ArticleWorld: Multi-Persistence Publishing Portal

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Starter-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16.4-4169E1?logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![H2 Database](https://img.shields.io/badge/H2-In--Memory-blue.svg)](https://www.h2database.com/)
[![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?logo=docker&logoColor=white)](https://www.docker.com/)

A modern, server-side rendered publishing platform designed for managing articles, authors, and magazine cataloging. This repository highlights a sophisticated multi-tier architecture in Spring Boot, showcasing the ability to dynamically switch between multiple persistence profiles (Spring Data, JPA, JDBC, or In-Memory Collections) without modifying core business services.

---

## 📑 Table of Contents
- [1. Executive Summary](#1-executive-summary)
- [2. System Architecture](#2-system-architecture)
- [3. Core Persistence Profiles](#3-core-persistence-profiles)
- [4. Custom Architectural Features](#4-custom-architectural-features)
- [5. Database Configurations](#5-database-configurations)
- [6. Detailed Setup & Installation](#6-detailed-setup--installation)
- [7. Authors & Contributors](#7-authors--contributors)
- [8. License](#8-license)

---

## 1. Executive Summary

The **Multi-Persistence Publishing Portal** solves a key software engineering pattern: decoupling application business logic from concrete persistence frameworks. Key implementations include:
- **Dynamic Repository Interfaces:** The service layer depends on generic repository abstractions. The active data-access technology (Spring Data JPA, Hibernate Entity Manager, Raw JDBC, or In-Memory List data structures) is resolved at boot time using Spring `@Profile` bindings.
- **Session History Auditing:** A custom auditing mechanism tracks user navigation and records timestamps and visited pages on a session basis.
- **Internationalization (i18n):** Features multi-language support dynamically translating views to English, Dutch (Nederlands), or French based on request locale parameters.

---

## 2. System Architecture

The application relies on Spring Boot’s dependency injection system to wire the appropriate repository implementation matching the active profile.

```mermaid
graph TD
    subgraph "Client Layer"
        Browser[Web Browser]
    end

    subgraph "Spring MVC Application Core"
        Controller[Controller Layer]
        SessionTracker[Session History Auditing]
        Service[Service Layer]
        RepoInterface[[Repository Interfaces]]
    end

    subgraph "Data Persistence Profiles"
        SD_Repo[Spring Data JPA Repos]
        JPA_Repo[Hibernate Entity Manager]
        JDBC_Repo[JDBC Templates / SQL]
        Coll_Repo[In-Memory Collections]
    end

    subgraph "Database Targets"
        Postgres[(PostgreSQL Container <br> Port 5433)]
        H2[(H2 In-Memory Database)]
    end

    Browser <-->|HTTP Request th:lang| Controller
    Controller -.->|intercepts page views| SessionTracker
    Controller --> Service
    Service --> RepoInterface

    RepoInterface -->|activeProfile: spring-data| SD_Repo
    RepoInterface -->|activeProfile: jpa| JPA_Repo
    RepoInterface -->|activeProfile: jdbc| JDBC_Repo
    RepoInterface -->|activeProfile: collections| Coll_Repo

    SD_Repo <--> Postgres
    JPA_Repo <--> Postgres
    JDBC_Repo <--> Postgres
    Coll_Repo <-->|RAM| InMem[(In-Memory List)]
    
    SD_Repo -.->|fallback / test| H2
```

---

## 3. Core Persistence Profiles

The application is structured to run with four distinct active profiles. Each profile represents a different engineering pattern:

1.  **`spring-data`** (Default Production): Uses Spring Data JPA repositories (`CrudRepository`) for automated query generation and entity lifecycle management.
2.  **`jpa`**: Standard Java Persistence API using direct `EntityManager` interactions and custom JPQL (Java Persistence Query Language) queries.
3.  **`jdbc`**: Executes raw SQL statements using Spring’s `JdbcTemplate` to map result sets manually back to domain entities.
4.  **`collections`**: Utilizes thread-safe, in-memory collection lists. This is a lightweight, mock-based persistence layer requiring no external database services.

---

## 4. Custom Architectural Features

### Session History Auditing
To monitor user activity, the application implements a session tracker:
*   Dynamically registers visited endpoints.
*   Preserves log history across controller request lifecycles.
*   Displays page view timelines with precise timestamps inside the UI.

### Dynamic Internationalization (i18n)
All views are constructed using Thymeleaf's translation selectors (`th:text="#{key}"`):
*   **Locales Supported**: English (`en`), Dutch (`nl`), French (`fr`).
*   **Implementation**: Configured with `LocaleResolver` and `LocaleChangeInterceptor` looking for dynamic `?lang=` request arguments.

---

## 5. Database Configurations

### 1. In-Memory H2 Database (Local Dev & Testing)
Used for rapid bootstrapping and isolated test cases.
*   **Console Path**: `http://localhost:8080/h2-console`
*   **URL**: `jdbc:h2:mem:articleworld`
*   **Credentials**: `sa` / `sa`

### 2. Dockerized PostgreSQL (Production Profile)
Ensures persistent, enterprise-ready storage.
*   **Service Port**: mapped from `5432` to `5433`
*   **Database Name**: `project`
*   **Credentials**: `spring` / `spring`

---

## 6. Detailed Setup & Installation

### 1. PostgreSQL Launch (Docker)
Initialize the containerized database:
```bash
cd db
docker-compose up -d
```

### 2. Launching with Specific Profiles
Start the application using the Gradle wrapper, selecting your preferred persistence layer:

```bash
# Run using default Spring Data JPA configuration
./gradlew bootRun

# Run using raw JDBC templates
./gradlew bootRun --args='--spring.profiles.active=jdbc'

# Run using Hibernate Entity Manager
./gradlew bootRun --args='--spring.profiles.active=jpa'

# Run with no database (In-memory Collections)
./gradlew bootRun --args='--spring.profiles.active=collections'
```
*   The application runs on **`http://localhost:8080/index`**.

---

## 7. Authors & Contributors

*   **Hasham Abdullah** - *Full-Stack Developer*

---

## 8. License

This project is licensed under the **MIT License** - see individual headers for details.
