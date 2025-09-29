# 🎬  ShortDrama_BE

Backend API for a short drama/movie application, built with **Spring Boot**, **PostgreSQL**, and **Google OAuth2** login.  
The project is containerized with **Docker** and orchestrated using **docker-compose**.

---

## 🚀 Tech Stack
- **Java 23** (JDK 23.0.2, Oracle)
- **Spring Boot 3.5.5**
- **Spring Security + JWT + OAuth2 (Google)**
- **PostgreSQL 15**
- **Maven 3.9.9**
- **Docker Engine 27.5.1**

---

## 📂 Project Structure

```
├── 📁 .git/ 🚫 (auto-hidden)
├── 📁 .idea/ 🚫 (auto-hidden)
├── 📁 .mvn/
│   └── 📁 wrapper/
│       └── 📄 maven-wrapper.properties
├── 📁 out/ 🚫 (auto-hidden)
├── 📁 src/
│   ├── 📁 main/
│   │   ├── 📁 java/
│   │   │   └── 📁 com/
│   │   │       └── 📁 example/
│   │   │           └── 📁 phimnganchill/
│   │   │               ├── 📁 config/
│   │   │               │   └── 📁 Exception/
│   │   │               │       ├── ☕ OAuth2Config.java
│   │   │               │       ├── ☕ ResourceNotFoundException.java
│   │   │               │       └── ☕ SecurityConfig.java
│   │   │               ├── 📁 controller/
│   │   │               │   ├── 📁 Enum/
│   │   │               │   │   ├── ☕ AuthProvider.java
│   │   │               │   │   └── ☕ Role.java
│   │   │               │   ├── 📁 adminController/
│   │   │               │   │   ├── ☕ EpisodeAdminController.java
│   │   │               │   │   └── ☕ MovieAdminController.java
│   │   │               │   ├── 📁 controllerImplement/
│   │   │               │   │   ├── ☕ CategoryControllerImplement.java
│   │   │               │   │   ├── ☕ EpisodeAdminControllerImplement.java
│   │   │               │   │   ├── ☕ EpisodeControllerImplement.java
│   │   │               │   │   ├── ☕ MovieAdminControllerImplement.java
│   │   │               │   │   ├── ☕ MovieControllerImplement.java
│   │   │               │   │   ├── ☕ MovieRootLinkControllerImplement.java
│   │   │               │   │   ├── ☕ PosterControllerImplement.java
│   │   │               │   │   └── ☕ RootLinkControllerImplement.java
│   │   │               │   ├── 📁 root/
│   │   │               │   │   └── ☕ RootLinkController.java
│   │   │               │   ├── 📁 rootLinkControllerImplement/
│   │   │               │   ├── ☕ CategoryController.java
│   │   │               │   ├── ☕ EpisodeController.java
│   │   │               │   ├── ☕ MovieController.java
│   │   │               │   ├── ☕ MovieRootLinkController.java
│   │   │               │   └── ☕ PosterController.java
│   │   │               ├── 📁 dto/
│   │   │               │   ├── 📁 request/
│   │   │               │   │   ├── ☕ CategoryRequest.java
│   │   │               │   │   ├── ☕ EpisodeRequest.java
│   │   │               │   │   └── ☕ MovieRequest.java
│   │   │               │   └── 📁 response/
│   │   │               │       ├── ☕ EpisodeResponse.java
│   │   │               │       └── ☕ MovieResponse.java
│   │   │               ├── 📁 filter/
│   │   │               │   └── ☕ JwtAuthenticationFilter.java
│   │   │               ├── 📁 model/
│   │   │               │   ├── ☕ Category.java
│   │   │               │   ├── ☕ Episode.java
│   │   │               │   ├── ☕ Movie.java
│   │   │               │   └── ☕ Users.java
│   │   │               ├── 📁 repository/
│   │   │               │   ├── ☕ CategoryRepository.java
│   │   │               │   ├── ☕ EpisodeRepository.java
│   │   │               │   ├── ☕ MovieRepository.java
│   │   │               │   └── ☕ UserRepository.java
│   │   │               ├── 📁 service/
│   │   │               │   ├── 📁 helper/
│   │   │               │   │   └── ☕ RootLink.java
│   │   │               │   ├── 📁 implement/
│   │   │               │   │   ├── ☕ CategoryServiceImplement.java
│   │   │               │   │   ├── ☕ EpisodeServiceImplement.java
│   │   │               │   │   ├── ☕ JwtServiceImplement.java
│   │   │               │   │   └── ☕ MovieServiceImplement.java
│   │   │               │   ├── 📁 security/
│   │   │               │   │   ├── ☕ CustomOAuth2UserService.java
│   │   │               │   │   ├── ☕ CustomUserDetails.java
│   │   │               │   │   ├── ☕ CustomUserDetailsService.java
│   │   │               │   │   └── ☕ JwtService.java
│   │   │               │   ├── ☕ CategeryService.java
│   │   │               │   ├── ☕ EpisodeService.java
│   │   │               │   └── ☕ MovieService.java
│   │   │               └── ☕ PhimnganchillApplication.java
│   │   └── 📁 resources/
│   │       ├── 📁 META-INF/
│   │       │   └── 📄 MANIFEST.MF
│   │       ├── 📁 static/
│   │       ├── 📁 templates/
│   │       └── 📄 application.properties 🚫 (auto-hidden)
│   └── 📁 test/
│       └── 📁 java/
│           └── 📁 com/
│               └── 📁 example/
│                   └── 📁 phimnganchill/
│                       └── ☕ PhimnganchillApplicationTests.java
├── 📁 target/ 🚫 (auto-hidden)
├── 🔒 .env 🚫 (auto-hidden)
├── 📄 .gitattributes
├── 🚫 .gitignore
├── 🐳 Dockerfile
├── 📝 HELP.md 🚫 (auto-hidden)
├── ⚙️ docker-compose.yml
├── 📄 mvnw
├── 🐚 mvnw.cmd
└── 📄 pom.xml
```


## ⚙️ Configuration

All sensitive values are stored in **`.env`** file (ignored by Git).  
Example `.env`:

```env
DB_URL=jdbc:postgresql://db:5432/phimnganchill
DB_USERNAME=postgres
DB_PASSWORD=yourpassword

GG_CLIENT_ID=your-google-client-id
GG_CLIENT_SECRET=your-google-client-secret
```

The application reads these values in application.properties:
```
spring.datasource.url=${SPRING_DATASOURCE_URL}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}

spring.security.oauth2.client.registration.google.client-id=${SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_GOOGLE_CLIENT_ID}
spring.security.oauth2.client.registration.google.client-secret=${SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_GOOGLE_CLIENT_SECRET}
```
## 🐳 Running with Docker
 1. Build the JAR 
 ```
mvn clean package -DskipTests

 ```
 2. Start with Docker Compose
 ```
 docker-compose up --build
```
This will start:

- app → Spring Boot backend on http://localhost:8080

- db → PostgreSQL 15 on port 5432
## 🔑 Features
- User authentication with Google OAuth2

- JWT-based session management

- CRUD APIs for:

- Movies

- Episodes

- Categories

- Streaming support for video episodes

- Image handling for episodes/posters

