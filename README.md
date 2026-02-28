# Spring Boot E-Commerce Backend API

A RESTful backend application built using Spring Boot that provides core e-commerce functionalities including
category and product management, pagination, sorting, validation, and global exception handling.

This project focuses on backend architecture, clean layered design, and REST API best practices.

---

## 🚀 Tech Stack

- Java 21
- Spring Boot 3
- Spring Data JPA
- Hibernate ORM
- H2 Database (In-memory)
- ModelMapper
- Maven
- REST APIs

---

## 📌 Features Implemented

- Category Management (Create, Read, Update, Delete)
- Product Management (Create, Read, Update, Delete)
- Pagination & Sorting
- Search by Category
- Search by Keyword
- DTO-based layered architecture
- Global Exception Handling
- Input Validation using Jakarta Validation
- Image Upload Support
- Clean Controller → Service → Repository structure

---

## 🏗️ Project Architecture

The project follows a layered architecture:

Controller → Service → Repository → Database

### Layer Responsibilities

**Controller Layer**  
Handles HTTP requests and responses.

**Service Layer**  
Contains business logic and validation rules.

**Repository Layer**  
Interacts with database using Spring Data JPA.

**Model Layer**  
Defines entity classes mapped to database tables.

**DTO Layer**  
Used to transfer data between layers securely.

**Exception Layer**  
Global exception handling using `@RestControllerAdvice`.

---

## 📂 API Endpoints Overview

### Category APIs

| Method | Endpoint | Description |
|--------|----------|------------|
| GET | `/api/public/categories` | Get all categories (pagination supported) |
| POST | `/api/public/categories` | Create new category |
| PUT | `/api/public/categories/{id}` | Update category |
| DELETE | `/api/admin/categories/{id}` | Delete category |

---

### Product APIs

| Method | Endpoint | Description |
|--------|----------|------------|
| POST | `/api/admin/categories/{categoryId}/product` | Add product to category |
| GET | `/api/public/products` | Get all products |
| GET | `/api/public/categories/{categoryId}/products` | Get products by category |
| GET | `/api/public/products/keyword/{keyword}` | Search product by keyword |
| PUT | `/api/admin/products/{productId}` | Update product |
| DELETE | `/api/admin/products/{productId}` | Delete product |
| PUT | `/api/products/{productId}/image` | Update product image |

---

## ⚙️ How to Run the Project

### 1. Clone Repository

git clone https://github.com/praful-dorle/springboot-ecommerce-api.git

### 2. Navigate to Project

cd springboot-ecommerce-api

### 3. Run Application

Using Maven:

mvn spring-boot:run

Or run directly from IDE.

Application will start on:

http://localhost:8080

---

## 🗄️ Database Configuration

Currently using H2 in-memory database.

H2 Console available at:

http://localhost:8080/h2-console

JDBC URL:
jdbc:h2:mem:test

---

## 🔄 Upcoming Improvements

- Spring Security implementation
- JWT-based authentication
- MySQL database integration
- Swagger (OpenAPI) documentation
- Role-Based Access Control (RBAC)

---

## 🎯 Purpose of This Project

This project was built to strengthen backend development skills including:

- REST API design
- Clean architecture
- Exception handling
- Data validation
- Pagination and sorting
- Layered system design

---

## 📌 Status

Actively improving and extending features.