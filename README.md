# 🌍 Tourist Management System (REST API)

---

## 📌 1. Project Overview

The Tourist Management System is a **RESTful web service** developed using **Spring Boot**. It is designed to manage tourist data, travel bookings, and destination details efficiently through API endpoints. The system supports CRUD operations and follows a clean layered architecture for better scalability and maintainability.

---

## 🏗️ 2. Layered Architecture (Spring Boot REST)

The application is structured into multiple layers:

---

### 🔹 1. Controller Layer (REST Controller)

* Handles HTTP requests (GET, POST, PUT, DELETE)
* Exposes REST API endpoints
* Uses `@RestController` annotation
* Communicates with Service Layer

👉 Example:

```java
@RestController
@RequestMapping("/tourists")
public class TouristController {

    @Autowired
    private TouristService service;

    @GetMapping("/{id}")
    public Tourist getTourist(@PathVariable int id) {
        return service.getTouristById(id);
    }
}
```

---

### 🔹 2. Service Layer

* Contains business logic
* Validates and processes data
* Acts as a bridge between Controller and Repository

👉 Example:

```java
@Service
public class TouristService {

    @Autowired
    private TouristRepository repository;

    public Tourist getTouristById(int id) {
        return repository.findById(id).orElse(null);
    }
}
```

---

### 🔹 3. Repository Layer

* Handles database operations
* Uses Spring Data JPA
* Extends JpaRepository

👉 Example:

```java
@Repository
public interface TouristRepository extends JpaRepository<Tourist, Integer> {
}
```

---

### 🔹 4. Entity Layer

* Represents database tables
* Uses JPA annotations like `@Entity`, `@Id`

👉 Example:

```java
@Entity
public class Tourist {

    @Id
    @GeneratedValue
    private int id;
    private String name;
    private String destination;
}
```

---

## 🔄 3. Request Flow

Client → Controller → Service → Repository → Database
Database → Repository → Service → Controller → Client

---

## 🚀 4. Features

* Add Tourist
* Update Tourist
* Delete Tourist
* View Tourist Details
* Manage Travel Data

---

## 🛠️ 5. Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* REST API

---

## 🔗 6. API Endpoints

| Method | Endpoint       | Description       |
| ------ | -------------- | ----------------- |
| GET    | /tourists      | Get all tourists  |
| GET    | /tourists/{id} | Get tourist by ID |
| POST   | /tourists      | Create tourist    |
| PUT    | /tourists/{id} | Update tourist    |
| DELETE | /tourists/{id} | Delete tourist    |

---

## 🔐 7. Future Enhancements

* JWT Authentication
* Payment Integration
* Admin Panel
* Frontend (React)

---

## 👨‍💻 8. Author

Ranjeet Yadav

---
