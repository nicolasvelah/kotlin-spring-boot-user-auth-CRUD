# Capmation API

Base project built with **Kotlin + Spring Boot**, featuring JWT authentication and **PostgreSQL (Neon)** integration.

---

## 🚀 Technologies
- [Kotlin](https://kotlinlang.org/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- Spring Security + JWT
- Spring Data JPA (Hibernate)
- PostgreSQL (Neon DB for cloud dev)
- Gradle build tool
- OpenAPI/Swagger UI (`/swagger-ui.html`)

---

## 📂 Project Structure

```
src/main/kotlin/com/capmation
 ├── CapmationApplication.kt      # Main application class
 ├── auth/                        # Authentication controller and logic
 ├── security/                    # Security config and JWT filters
 ├── domain/user/                 # User entity
 ├── repository/user/             # User repository
 ├── service/user/                # User services
 └── bootstrap/                   # Initial data seeding (BootData)
```

---

## ⚙️ Configuration

The project uses **Spring profiles**:

- `application.properties`: base config (common to all environments).
- `application-dev.properties`: development profile (loads credentials from external file).
- `application-prod.properties`: production profile (uses env vars/secret manager).

### Environment Variables (example)

Create a local file `config/dev.env.properties` (ignored by git):

```properties
SPRING_DATASOURCE_URL=jdbc:postgresql://ep-xxxxx-pooler.eastus2.azure.neon.tech:5432/neondb?sslmode=require&channel_binding=require
SPRING_DATASOURCE_USERNAME=neondb_owner
SPRING_DATASOURCE_PASSWORD=********

APP_JWT_SECRET=super-secret-key
```

An example template is provided: `config/dev.env.properties.example`.

---

## ▶️ How to Run

### Development
```bash
# Windows PowerShell
.\gradlew.bat bootRun --args="--spring.profiles.active=dev"
```

### Production
```bash
.\gradlew.bat bootJar

# Define environment variables before running
$env:SPRING_PROFILES_ACTIVE="prod"
$env:SPRING_DATASOURCE_URL="jdbc:postgresql://..."
$env:SPRING_DATASOURCE_USERNAME="..."
$env:SPRING_DATASOURCE_PASSWORD="..."
$env:APP_JWT_SECRET="super-secret"

java -jar build/libs/capmation-0.0.1-SNAPSHOT.jar
```

---

## 🔑 Initial Endpoints

- `POST /auth/login` → accepts `username` + `password`, returns JWT token.
- `GET /me` → requires valid JWT, returns authenticated user info.
- `GET /swagger-ui.html` → Swagger UI for testing.

---

## 👨‍💻 Team Guidelines

- Never commit `config/dev.env.properties` → it is ignored by git.
- Use `config/dev.env.properties.example` as a template for new developers.
- Each developer defines their own credentials locally.
- In production, always rely on environment variables or secret managers (no plain files).

---

## 📝 TODO
- Add DB migrations with Flyway or Liquibase.
- Write unit/integration tests.
- Configure CI/CD pipeline.
- Centralized logging management.

---

## 👤 Author

This project is authored and maintained by **Nicolás Velah**.  
It is part of a professional portfolio and serves as the starting point for new backend projects requiring authentication and role management.

---

## 📜 License

This project is the intellectual property of **Nicolás Velah**.  
It may be used for **educational and reference purposes**.  
For **commercial use**, explicit permission from the author is required.

---

## 🤝 For Recruiters / Hiring Managers

This project demonstrates:

- Implementation of **Clean Architecture** and **Dependency Injection** in Node.js/TypeScript.  
- Secure **JWT authentication** with refresh tokens.  
- **Role-based authorization** middleware and user management.  
- Modular controllers and route structure for scalability.  
- Professional coding standards, environment configuration, and error handling.  

It highlights the ability to deliver **production-ready backend systems** with a strong emphasis on maintainability, security, and developer experience.  
