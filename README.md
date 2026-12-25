<div align="center">

# 🚀 Full-Stack Todo System
### Scalable Spring Boot Application with React UI, Docker & Nginx Load Balancing

A full-stack Todo Management System built using **Java, Spring Boot, MySQL, React, Vite, Docker, and Nginx** — demonstrating real-world backend scaling through multiple application instances behind a Round Robin reverse proxy.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react&logoColor=61DAFB)
![Vite](https://img.shields.io/badge/Vite-646CFF?style=for-the-badge&logo=vite&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Nginx](https://img.shields.io/badge/Nginx-009639?style=for-the-badge&logo=nginx&logoColor=white)

</div>

---

## 🌟 Project Overview

This project goes beyond basic CRUD by combining a clean **React frontend** with a **distributed Spring Boot backend architecture**.

Instead of relying on a single server, two independent Spring Boot instances run behind an **Nginx load balancer** containerized in Docker. Requests from both the browser UI and Postman flow through Nginx, which distributes traffic evenly using **Round Robin**.

> **Goal:** Understand horizontal scaling, reverse proxying, load balancing, API pagination, and end-to-end full-stack integration through hands-on implementation.

---

## 🏗️ System Architecture

```text
          +---------------------+
          |   CLIENT / BROWSER  |
          |  React + Vite UI    |
          +----------+----------+
                     |
          Vite Proxy (/api -> :8080)
          or Direct Postman Request
                     |
                     v
          +---------------------+
          |     NGINX PROXY     |
          |    Docker : 8080    |
          +----------+----------+
                     |
                ROUND ROBIN
                 /       \
                /         \
               v           v
      +--------------+  +--------------+
      |  INSTANCE-1  |  |  INSTANCE-2  |
      |  Port: 8081  |  |  Port: 8082  |
      +------+-------+  +------+-------+
             |                 |
             +--------+--------+
                      |
                      v
              +---------------+
              |     MySQL     |
              | todo_system_  |
              |      kec      |
              +---------------+
```

---

## ⚙️ Technology Stack

| Layer | Technology | Purpose |
|---|---|---|
| **Frontend** | React, Vite, CSS3 | Responsive Todo UI with pastel light-milk theme & pagination |
| **Backend** | Java, Spring Boot | RESTful API & business logic |
| **Persistence** | Spring Data JPA, Hibernate | ORM & paginated database access |
| **Database** | MySQL | Persistent storage for todo records |
| **Load Balancer** | Nginx | Reverse proxy & Round Robin traffic distribution |
| **Containerization** | Docker | Running the Nginx reverse proxy container |
| **Build Tool** | Maven | Backend dependency & package management |
| **API Testing** | Postman | Direct endpoint & load-balancing verification |

---

## ✨ Key Features

- **Full CRUD Operations:** Create, read, update, toggle completion, and delete todos from the React UI or REST API.
- **Server-Side Pagination:** Efficient page-based loading with dynamic sorting via Spring Data `Pageable`.
- **Responsive Pastel UI:** Clean light-milk theme with pink → lavender → sky-blue wave styling, custom checkboxes, and mobile support.
- **Horizontal Scaling:** Multiple Spring Boot backend instances running independently on ports `8081` and `8082`.
- **Round Robin Load Balancing:** Nginx forwards incoming traffic across upstream servers seamlessly.
- **Instance Identification:** Dedicated `/instance` endpoint to observe live request distribution.
- **Vite Dev Proxy:** Proxies `/api` requests cleanly from the React dev server to Nginx (`http://localhost:8080`).

---

## 📡 REST API Reference

Base path: `/api/todo` (accessible via `http://localhost:8080`)

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/todo/posttodo` | Create a new todo (`201 Created`) |
| `GET` | `/api/todo/getalltodos` | Retrieve all todos |
| `GET` | `/api/todo/gettodo/{id}` | Retrieve a single todo by ID |
| `POST` | `/api/todo/updatetodo/{id}` | Update title, description, or completion status |
| `DELETE` | `/api/todo/deletetodo/{id}` | Delete a todo by ID (`204 No Content`) |
| `GET` | `/api/todo/pagination?page=0&size=10` | Paginated todos (`page` and `size` params) |
| `GET` | `/api/todo/page?page=0&size=5&sort=id,desc` | Paginated & sorted todos using Spring `Pageable` |
| `GET` | `/instance` | Returns the backend instance handling the request |

### Example Request Body (`POST /api/todo/posttodo`)

```json
{
  "title": "Learn Spring Boot",
  "description": "Build a scalable Todo REST API with Nginx",
  "completed": false
}
```

### Instance Identification Responses

```text
Request handled by instance: INSTANCE-1
```

```text
Request handled by instance: INSTANCE-2
```

---

## 🐳 Docker & Nginx Configuration

File: `nginx/nginx.conf`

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

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK**
- **Maven**
- **Node.js & npm**
- **MySQL Server**
- **Docker Desktop**
- **Postman** (optional, for API testing)

### 1. Clone the repository

```bash
git clone https://github.com/Yogasree-21122006/Spring_Todo_Application.git
cd Spring_Todo_Application
```

### 2. Configure MySQL

Create the database:

```sql
CREATE DATABASE todo_system_kec;
```

Update your MySQL credentials in `src/main/resources/application.properties` (or pass them via environment variables).

### 3. Build the Spring Boot backend

```bash
mvn clean package -DskipTests
```

### 4. Start Backend Instance 1

```bash
java -jar target/todo-0.0.1-SNAPSHOT.jar --server.port=8081 --app.instance-id=INSTANCE-1
```

### 5. Start Backend Instance 2

Open a second terminal:

```bash
java -jar target/todo-0.0.1-SNAPSHOT.jar --server.port=8082 --app.instance-id=INSTANCE-2
```

### 6. Start Nginx using Docker

From the project root on Windows CMD (adjust the host path if cloned elsewhere):

```cmd
docker run -d --name todo-nginx -p 8080:80 -v "D:\System Design\todo\nginx\nginx.conf:/etc/nginx/nginx.conf:ro" nginx:alpine
```

Verify load balancing:

```http
GET http://localhost:8080/instance
```

Refresh or resend the request multiple times to observe alternating responses between `INSTANCE-1` and `INSTANCE-2`.

### 7. Start the React Frontend

Open a new terminal:

```bash
cd todo-frontend
npm install
npm run dev
```

Open the local URL printed by Vite (usually `http://localhost:5173`). All `/api` requests are automatically proxied to Nginx at `http://localhost:8080`.

### 8. Verify data in MySQL (Optional)

```sql
USE todo_system_kec;
SELECT * FROM todo ORDER BY id DESC;
```

---

## 📂 Project Structure

```text
Spring_Todo_Application/
│
├── nginx/
│   └── nginx.conf
│
├── src/
│   └── main/
│       ├── java/com/example/todo/
│       │   ├── controller/
│       │   │   ├── TodoController.java
│       │   │   └── instanceController.java
│       │   ├── dto/
│       │   │   └── TodoRequest.java
│       │   ├── model/
│       │   │   └── TodoModel.java
│       │   ├── repository/
│       │   │   └── TodoRepository.java
│       │   ├── service/
│       │   │   ├── TodoService.java
│       │   │   └── TodoServiceImp.java
│       │   └── TodoApplication.java
│       └── resources/
│           └── application.properties
│
├── todo-frontend/
│   ├── src/
│   │   ├── api.js
│   │   ├── App.css
│   │   ├── App.jsx
│   │   ├── index.css
│   │   └── main.jsx
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
│
├── pom.xml
└── README.md
```

---

## 🧠 System Design Concepts Explored

- Horizontal Scaling & Multi-Instance Deployment
- Reverse Proxy Routing with Nginx
- Round Robin Load Balancing
- Docker Containerization
- Server-Side Pagination & Sorting
- Frontend ↔ Proxy ↔ Backend ↔ Database Integration
- RESTful API Design with Spring Boot

---

## 👩‍💻 Author

**Yoga Sree S**
B.Tech – Artificial Intelligence and Data Science
GitHub: [@Yogasree-21122006](https://github.com/Yogasree-21122006)

---

<div align="center">

⭐ *If you found this project helpful or interesting, consider giving it a star!*

</div>
