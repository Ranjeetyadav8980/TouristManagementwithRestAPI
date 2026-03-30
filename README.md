# 🌍 Tourist Management System

---

## 📌 1. Project Overview

The Tourist Management System is a web-based application developed using the **Spring MVC framework**. It is designed to manage tourist information, travel bookings, and destination details efficiently. The system allows users to perform CRUD operations and ensures proper organization of tourism-related data.

---

## 🎯 2. Objectives

* To simplify the management of tourist data
* To provide an efficient booking system
* To maintain destination and travel records
* To implement MVC architecture in a real-world project

---

## 🚀 3. Features

### 👤 Tourist Management

* Add new tourist
* Update tourist details
* Delete tourist
* View tourist list

### 🧳 Booking Management

* Create booking
* Update booking
* Cancel booking

### 📍 Destination Management

* Add destinations
* View destination details

---

## 🏗️ 4. Architecture (Layered)

The project follows a **layered architecture**:

### 🔹 Controller Layer

* Handles HTTP requests
* Maps URLs to methods
* Returns responses (JSP/JSON)

### 🔹 Service Layer

* Contains business logic
* Processes data before sending to repository

### 🔹 Repository Layer

* Handles database operations
* Uses Spring Data JPA

### 🔹 Entity Layer

* Represents database tables
* Uses JPA annotations

---

## 🛠️ 5. Technologies Used

* Java
* Spring MVC
* Spring Data JPA / Hibernate
* MySQL
* JSP / Thymeleaf
* HTML, CSS
* Maven

---

## 📂 6. Project Structure

src/main/java/com/tourist
├── controller
├── service
├── repository
├── entity
└── config

---

## ⚙️ 7. Setup Instructions

### 1. Clone Repository

git clone https://github.com/your-username/tourist-management.git

### 2. Open in IDE

Import into Eclipse / IntelliJ

### 3. Configure Database

Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/touristdb
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update

---

### 4. Run Application

mvn spring-boot:run

---

## 🔗 8. API Endpoints

| Method | Endpoint       | Description       |
| ------ | -------------- | ----------------- |
| GET    | /tourists      | Get all tourists  |
| GET    | /tourists/{id} | Get tourist by ID |
| POST   | /tourists      | Add tourist       |
| PUT    | /tourists/{id} | Update tourist    |
| DELETE | /tourists/{id} | Delete tourist    |

---

## 📸 9. Sample JSON

{
"name": "Ranjeet",
"destination": "Goa",
"budget": 20000
}

---

## 🔐 10. Future Enhancements

* User Authentication (JWT)
* Payment Integration
* Travel History Tracking
* Admin Dashboard
* Frontend using React

---

## 👨‍💻 11. Author

Ranjeet Yadav

---

## ⭐ 12. Support

If you like this project, please give it a ⭐ on GitHub!

---
