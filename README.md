# 🚀 CRUD Application - Spring Boot

## 📌 Overview

This project is a **RESTful CRUD (Create, Read, Update, Delete) API** built using **Spring Boot**.  
It provides endpoints to manage resources efficiently, following best practices in backend development.

The application demonstrates:

- Layered architecture (Controller → Service → Repository)
- DTO pattern for data transfer
- Clean and maintainable code structure

---

## 🛠️ Tech Stack

- Java 17  
- Spring Boot 3.2.1  
- Spring Web (REST API)  
- Spring Data JPA (Hibernate)  
- Spring Validation  
- H2 Database (In-Memory)  
- Maven  
- Lombok  

---

## 📂 Project Structure

```
src/main/java/com/example/crudapp
│
├── controller     # REST Controllers (API endpoints)
├── service        # Business logic
├── repository     # Data access layer (JPA)
├── dto            # Data Transfer Objects
├── entity         # JPA Entities
├── mapper         # Entity ↔ DTO mapping
└── exception      # Custom exceptions & handlers
```

---

## ⚙️ Features

- ✅ Create a new resource  
- 📄 Retrieve all resources  
- 🔍 Retrieve resource by ID  
- ✏️ Update existing resource  
- ❌ Delete resource  
- 📦 DTO mapping for clean API responses  
- 🧠 Exception handling  

---

## 🔗 API Endpoints

| Method | Endpoint           | Description        |
|--------|-------------------|--------------------|
| POST   | /api/users        | Create a new user  |
| GET    | /api/users        | Get all users      |
| GET    | /api/users/{id}   | Get user by ID     |
| PUT    | /api/users/{id}   | Update user        |
| DELETE | /api/users/{id}   | Delete user        |

---

## ▶️ Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/CodeVoyager42-cyber/springCrud.git
```

---

### 2. Configure database (H2)

Add this in `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3. Run the application

```bash
mvn spring-boot:run
```

---

## 🧪 Testing the API

You can test endpoints using:

- Postman  
---

## 📸 Example Request

### Create User

```http
POST /api/users
```

```json
{
  "name": "John Doe",
  "email": "john@example.com"
}
```

---

## 📤 Example Response

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com"
}
```

---

## 🧠 Key Concepts Used

- Dependency Injection  
- REST API design  
- DTO Pattern  
- Repository Pattern  
- Exception Handling  

---

## 📌 Future Improvements

- 🔐 Add authentication (JWT)  
- 📄 Add pagination & sorting  
- 🧪 Unit & integration testing  
- 📊 API documentation with Swagger  

---

## 👨‍💻 Author

**EL BAHRAOUI Mouad**

---

## 📄 License

This project is open-source and available under the MIT License.
