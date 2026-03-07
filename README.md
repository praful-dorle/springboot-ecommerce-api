# Spring Boot E-Commerce Backend API

A RESTful backend application built using **Spring Boot** that provides core e-commerce functionalities such as **category and product management, pagination, searching, validation, and global exception handling**.

The project demonstrates a **clean layered architecture** using Spring Boot, JPA/Hibernate, and MySQL.

---

## 🚀 Tech Stack

* Java 17
* Spring Boot 3
* Spring Data JPA
* Hibernate ORM
* MySQL Database
* ModelMapper
* Maven
* REST APIs

---

## 📌 Features Implemented

* Category Management (Create, Read, Update, Delete)
* Product Management (Create, Read, Update, Delete)
* Pagination & Sorting
* Search Products by Category
* Search Products by Keyword
* DTO-based Layered Architecture
* Global Exception Handling
* Input Validation using Jakarta Validation
* Image Upload Support

---

## 🏗️ Project Architecture

The project follows a **layered architecture**:

Client → Controller → Service → Repository → Database

### Layer Responsibilities

**Controller Layer**
Handles HTTP requests and returns API responses.

**Service Layer**
Contains business logic and application rules.

**Repository Layer**
Handles database operations using Spring Data JPA.

**Entity Layer**
Defines database tables using JPA annotations.

**DTO Layer**
Transfers data safely between API and service layers.

**Exception Layer**
Centralized exception handling using `@RestControllerAdvice`.

---

## 🗄️ Database

The project initially used **H2 in-memory database** for development and was later migrated to **MySQL** for a more production-like environment.

Hibernate automatically generates tables based on JPA entity classes.

Example table created by Hibernate:

categories
- category_id (Primary Key)
- category_name

product
- product_id (Primary Key)
- product_name
- price
- discount
- special_price
- quantity
- category_id (Foreign Key)

Relationships are managed using JPA annotations such as:

* `@OneToMany`
* `@ManyToOne`
* `@JoinColumn`

---

## 📂 API Endpoints Overview

### Category APIs

| Method | Endpoint                      | Description                               |
| ------ | ----------------------------- | ----------------------------------------- |
| GET    | `/api/public/categories`      | Get all categories (pagination supported) |
| POST   | `/api/public/categories`      | Create new category                       |
| PUT    | `/api/public/categories/{id}` | Update category                           |
| DELETE | `/api/admin/categories/{id}`  | Delete category                           |

---

### Product APIs

| Method | Endpoint                                       | Description                |
| ------ | ---------------------------------------------- | -------------------------- |
| POST   | `/api/admin/categories/{categoryId}/product`   | Add product to category    |
| GET    | `/api/public/products`                         | Get all products           |
| GET    | `/api/public/categories/{categoryId}/products` | Get products by category   |
| GET    | `/api/public/products/keyword/{keyword}`       | Search products by keyword |
| PUT    | `/api/admin/products/{productId}`              | Update product             |
| DELETE | `/api/admin/products/{productId}`              | Delete product             |
| PUT    | `/api/products/{productId}/image`              | Update product image       |

---

## 📬 API Request & Response Examples

### Create Category

POST `/api/public/categories`

Request

```json
{
  "categoryName": "Electronics"
}
```

Response

```json
{
  "categoryId": 1,
  "categoryName": "Electronics"
}
```

---

### Get All Categories (Pagination)

GET `/api/public/categories?pageNumber=0&pageSize=5`

Response

```json
{
  "content": [
    {
      "categoryId": 1,
      "categoryName": "Electronics"
    }
  ],
  "pageNumber": 0,
  "pageSize": 5,
  "totalElements": 1,
  "totalPages": 1,
  "lastPage": true
}
```

---

### Add Product to Category

POST `/api/admin/categories/{categoryId}/product`

Request

```json
{
  "productName": "Laptop",
  "description": "Gaming Laptop",
  "price": 90000,
  "discount": 10,
  "quantity": 5
}
```

Response

```json
{
  "productId": 1,
  "productName": "Laptop",
  "price": 90000,
  "discount": 10,
  "specialPrice": 81000,
  "quantity": 5
}
```

---

## ⚙️ How to Run the Project

### 1. Clone Repository

```
git clone https://github.com/praful-dorle/springboot-ecommerce-api.git
```

### 2. Navigate to Project

```
cd springboot-ecommerce-api
```

### 3. Configure MySQL

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/myapp
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Run Application

```
mvn spring-boot:run
```

Application starts at:

```
http://localhost:8080
```

---

## 🔄 Upcoming Improvements

* Spring Security Implementation
* JWT Authentication
* Role-Based Access Control (RBAC)
* Swagger / OpenAPI Documentation
* Docker Containerization

---

## 🎯 Purpose of This Project

This project was built to strengthen backend development skills in:

* REST API design
* Clean layered architecture
* Database interaction using JPA/Hibernate
* Exception handling
* Input validation
* Pagination and sorting

---

## 📌 Status

Actively improving and extending features as part of backend development practice.
