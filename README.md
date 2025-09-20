School Management System

A School Management System built using Java, Spring Boot, Spring Data JPA, Spring Security, Redis, Kafka, and PostgreSQL to manage students, teachers, and users efficiently. This system allows CRUD operations, authentication, and real-time notifications using Kafka.

Table of Contents

Features

Tech Stack

Architecture

Installation

Configuration

Usage

API Endpoints

Kafka Integration

Database

Contributing

License

Features

User authentication and authorization using Spring Security

CRUD operations for Students, Teachers, and Users

Redis caching for faster data retrieval

Kafka messaging for real-time event processing

PostgreSQL database for persistent storage

Spring Boot DevTools for faster development and live reload

Logging with SLF4J and Logback

Tech Stack

Backend: Java 17, Spring Boot 3

Database: PostgreSQL

Caching: Redis

Messaging: Apache Kafka

ORM: Hibernate, JPA

Security: Spring Security, JWT (if implemented)

Build Tool: Maven

Containerization: Docker (optional)

Architecture

The project follows a microservices-ready architecture using:

Controller Layer – REST endpoints for client interaction

Service Layer – Business logic

Repository Layer – Database interactions using Spring Data JPA

Messaging Layer – Kafka producers and consumers for real-time events

Cache Layer – Redis for caching frequently accessed data

Client
│
▼
Controller Layer
│
▼
Service Layer
│
├─ Repository Layer (PostgreSQL)
│
└─ Kafka Messaging Layer
│
└─ Redis Cache Layer

Installation

Clone the repository

git clone https://github.com/your-username/school-management-system.git
cd school-management-system


Build the project using Maven

mvn clean install


Run the Spring Boot application

mvn spring-boot:run


Open in browser:

http://localhost:8080

Configuration

Update application.properties or application.yml:

# Server
server.port=8080

# PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/school_db
spring.datasource.username=postgres
spring.datasource.password=your_password

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Kafka
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.group-id=school-group
spring.kafka.consumer.auto-offset-reset=latest

# Redis
spring.redis.host=localhost
spring.redis.port=6379

Usage

a)Use Postman or any REST client to interact with the APIs

b)Register users and login using Spring Security authentication

c)Perform CRUD operations on Students and Teachers

d)View cached data for faster response

e)Consume and produce real-time events via Kafka topics

API Endpoints
Entity	HTTP Method	Endpoint	Description
Student	GET	/api/students	Get all students
Student	POST	/api/students	Add a new student
Student	GET	/api/students/{id}	Get student by ID
Student	PUT	/api/students/{id}	Update student details
Student	DELETE	/api/students/{id}	Delete student
Teacher	GET	/api/teachers	Get all teachers
Teacher	POST	/api/teachers	Add a new teacher
Teacher	GET	/api/teachers/{id}	Get teacher by ID
Teacher	PUT	/api/teachers/{id}	Update teacher details
Teacher	DELETE	/api/teachers/{id}	Delete teacher

Note: Add JWT authentication header if security is enabled.

Kafka Integration

Topic: school-events

Producer: Sends messages for student or teacher updates

Consumer: Listens for messages and updates relevant caches or triggers events

Database

PostgreSQL is used as the primary database

Tables are auto-created via Hibernate (spring.jpa.hibernate.ddl-auto=update)

Sample tables:

students

teachers

users

Contributing

Fork the project

Create a new branch (git checkout -b feature/your-feature)

Commit your changes (git commit -m 'Add new feature')

Push to the branch (git push origin feature/your-feature)

Open a Pull Request
