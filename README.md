# 🚀 TODO SYSTEM
### A Scalable Backend Application with Nginx Load Balancing

A backend-focused Todo Management System built using **Java, Spring Boot, MySQL, Docker, and Nginx**.

This project explores how backend applications can handle incoming traffic through multiple application instances using a reverse proxy and load balancing.

---

## 🌟 Project Overview

This project goes beyond basic CRUD operations by introducing a simple distributed backend architecture.

Instead of depending on a single Spring Boot instance, the application runs multiple instances behind an Nginx load balancer.

**The goal:** Understand horizontal scaling, reverse proxying, request distribution, and backend architecture through practical implementation.

## 🏗️ System Architecture

```text
                 CLIENT
                   |
                   |
             POSTMAN REQUEST
                   |
                   v
          +------------------+
          |   NGINX PROXY    |
          |  Docker : 8080   |
          +------------------+
                   |
             ROUND ROBIN
              /       \
             /         \
            v           v
    +-------------+  +-------------+
    | INSTANCE 1  |  | INSTANCE 2  |
    | Port: 8081  |  | Port: 8082  |
    +-------------+  +-------------+
            |           |
            +-----+-----+
                  |
                  v
             +---------+
             |  MYSQL  |
             |Database |
             +---------+
```

## ⚙️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | REST API development |
| Spring Data JPA | Database interaction |
| MySQL | Persistent data storage |
| Docker | Containerization |
| Nginx | Reverse proxy and load balancing |
| Postman | API testing |
| Maven | Build management |

## ✨ Key Features

- REST API development using Spring Boot.
- MySQL database integration.
- JPA-based persistence.
- Multiple Spring Boot application instances.
- Nginx reverse proxy configuration.
- Round Robin load balancing.
- Docker-based Nginx deployment.
- Instance identification for observing request distribution.

## 🔄 Load Balancing Implementation

Two Spring Boot instances run independently:

- **INSTANCE-1:** Port 8081
- **INSTANCE-2:** Port 8082

Nginx listens on port 8080 and forwards incoming requests to the configured backend instances.

Nginx uses its default Round Robin algorithm to distribute requests between available upstream servers.

### Instance Identification API

```http
GET /instance
```

Direct instance testing:

```http
GET http://localhost:8081/instance
GET http://localhost:8082/instance
```

Through Nginx:

```http
GET http://localhost:8080/instance
```

Example responses:

```text
Request handled by instance: INSTANCE-1
```

```text
Request handled by instance: INSTANCE-2
```

## 🐳 Docker & Nginx Configuration

Nginx upstream configuration:

```nginx
events {
}

http {
    upstream todo_backend {
        server host.docker.internal:8081;
        server host.docker.internal:8082;
    }

    server {
        listen 80;

        location / {
            proxy_pass http://todo_backend;
            proxy_set_header Host $host;
            proxy_set_header X-Real-IP $remote_addr;
            proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
            proxy_set_header X-Forwarded-Proto $scheme;
        }
    }
}
```

## 🚀 Getting Started

### Prerequisites

- Java JDK
- Maven
- MySQL Server
- Docker Desktop
- Postman

### 1. Clone the repository

```bash
git clone https://github.com/Yogasree-21122006/Spring_Todo_Application.git
```

### 2. Navigate to the project

```bash
cd Spring_Todo_Application
```

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE todo_system_kec;
```

Configure your database connection and credentials in `application.properties` or through environment variables.

### 4. Build the application

```bash
mvn clean package -DskipTests
```

### 5. Start Backend Instance 1

```bash
java -jar target/todo-0.0.1-SNAPSHOT.jar --server.port=8081 --app.instance-id=INSTANCE-1
```

### 6. Start Backend Instance 2

Open another terminal:

```bash
java -jar target/todo-0.0.1-SNAPSHOT.jar --server.port=8082 --app.instance-id=INSTANCE-2
```

### 7. Start Nginx using Docker

Run from the project root on Windows CMD:

```cmd
docker run -d --name todo-nginx -p 8080:80 -v "D:\System Design\todo\nginx\nginx.conf:/etc/nginx/nginx.conf:ro" nginx:alpine
```

For a different project location, update the host path accordingly.

### 8. Test the application

Send a GET request:

```http
http://localhost:8080/instance
```

Observe which backend instance handles each request.

## 📂 Project Structure

```text
todo/
│
├── nginx/
│   └── nginx.conf
│
├── src/
│   └── main/
│       ├── java/com/example/todo/
│       │   ├── controller/
│       │   ├── dto/
│       │   ├── model/
│       │   ├── repository/
│       │   ├── service/
│       │   └── TodoApplication.java
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
└── README.md
```

## 🧠 System Design Concepts Explored

- Horizontal Scaling
- Reverse Proxy
- Load Balancing
- Round Robin Algorithm
- Multiple Application Instances
- Docker Containerization
- Backend Request Routing
- Database Integration

## 🎯 Project Objective

The primary objective is to understand how a backend application evolves from a single-instance application into a multi-instance architecture.

This project serves as a practical exploration of backend engineering and foundational system design concepts.

## 👩‍💻 Author

**Yoga Sree S**

B.Tech – Artificial Intelligence and Data Science

GitHub: [Yogasree-21122006](https://github.com/Yogasree-21122006)

---

⭐ If you find this project interesting, feel free to explore the repository!
