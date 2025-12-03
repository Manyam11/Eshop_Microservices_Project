
# E-Shop Microservices (Sample Project)

**Short description:** A mini e-commerce platform demonstrating microservices architecture: Product Service, Order Service, Auth Service, and a React frontend. Includes REST APIs, JWT-based authentication, MySQL persistence, and Docker Compose for local deployment. This project is intended as a portfolio / GitHub project to showcase backend and frontend skills.

## Features
- Product catalog (CRUD)
- Place order (create order with products)
- JWT authentication (signup/login)
- Dockerized services with Docker Compose
- Sample unit tests (JUnit + Mockito) in backend services

## Tech stack
- Backend: Java, Spring Boot, Spring Data JPA, Spring Security (JWT)
- Frontend: React, Create React App
- Database: MySQL (Docker)
- Containerization: Docker, Docker Compose
- Testing: JUnit, Mockito

## Repo structure (what you'll find here)
- product-service/         (Spring Boot app)
- order-service/           (Spring Boot app)
- auth-service/            (Spring Boot app - authentication)
- frontend/                (React app)
- docker-compose.yml       (orchestration)
- README.md

## How to run (locally via Docker Compose)
1. Install Docker & Docker Compose.
2. From the project root run:
   ```bash
   docker-compose up --build
   ```
3. Services:
   - Frontend: http://localhost:3000
   - Auth service: http://localhost:8081
   - Product service: http://localhost:8082
   - Order service: http://localhost:8083

## Notes
- This scaffold contains working controllers, DTOs, and sample configuration. You will need to add real business logic and persist sample data as needed.
- Replace JWT secret and database passwords in production with environment-secured secrets.
