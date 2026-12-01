📦 Product Management System

A backend application developed using **Java and Spring Boot** to manage product information through REST APIs.

## 🚀 About the Project

The Product Management System is a backend web application built using Spring Boot. It provides REST API functionality to manage product records and perform basic product management operations.

## ✨ Features

- Add new products
- View product details
- Update product information
- Delete products
- REST API-based backend

## 🛠️ Tech Stack

- Java
- Spring Boot
- Maven
- REST API
- GitHub

## ⚙️ How to Run

1. Clone the repository.
2. Open the project in Eclipse.
3. Make sure Java is installed.
4. Run the Spring Boot application.
5. Access the API using your API testing tool or frontend.

## 📌 Project Purpose

This project was developed to learn and implement backend development using Java, Spring Boot, and REST API concepts.

---

**Developed as a Java Spring Boot Product Management project.**
## 🔗 API Endpoints

Base URL: `http://localhost:8080`

### 📦 Product CRUD APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/products` | Get all products |
| POST | `/api/v1/products` | Add a new product |
| GET | `/api/v1/products/{id}` | Get product by ID |
| PUT | `/api/v1/products/{id}` | Update product |
| DELETE | `/api/v1/products/{id}` | Delete product |

### 📊 Report APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/products/reports/price?minPrice=` | Filter products by minimum price |
| GET | `/api/v1/products/reports/category?category=` | Filter products by category |
| GET | `/api/v1/products/reports/top-stock?limit=` | Get products with top stock |

### 📝 Product Fields

- **ProductID** – Automatically generated ID
- **ProductName** – Name of the product
- **Category** – Product category
- **Price** – Product price (must be greater than 0)
- **Quantity** – Product stock quantity (cannot be negative)
