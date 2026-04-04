# Finance Dashboard Backend

## Overview
The Finance Dashboard Backend is a Spring Boot–based REST API designed to manage financial records, user roles, and dashboard analytics.

The system provides secure, role-based access to financial data and exposes well-structured endpoints for CRUD operations, aggregation, and reporting.

This project demonstrates backend engineering practices including API design, layered architecture, validation, access control, rate limiting, and documentation.

---

## Key Features

### 1. User and Role Management
- Create and manage users
- Assign roles: `VIEWER`, `ANALYST`, `ADMIN`
- Activate/deactivate user accounts
- Role-based access control enforced at API level

### 2. Financial Records Management
- Create, update, delete financial records
- Fields include amount, type, category, date, and description
- Supports filtering based on type, category, and date

### 3. Dashboard Analytics
- Total income
- Total expenses
- Net balance
- Category-wise summary
- Monthly trends
- Recent transactions

### 4. Authentication & Security
- JWT-based authentication
- Secure endpoints using Spring Security
- Role-based authorization using method-level security

### 5. Validation & Error Handling
- Input validation using Jakarta Validation
- Standardized API response structure
- Global exception handling

### 6. API Documentation
- Swagger / OpenAPI integration
- DTO-level documentation with examples
- Clear request and response formats
- Swagger UI (Local):

Interactive API documentation is available via Postman:
```
https://documenter.getpostman.com/view/46588598/2sBXionVdQ
```
This includes all endpoints with request/response examples for easy testing.

---

## Feature Highlights

- User & Role Management
- Financial Records CRUD
- Advanced Filtering (date, category, type)
- Dashboard Analytics (totals, trends)
- Role-Based Access Control (RBAC)
- Input Validation & Global Error Handling
- Persistent Storage with MySQL

## Tech Stack

- **Java** 17+
- **Spring Boot** 3.x
- **Spring Security**
- **Spring Data JPA**
- **MySQL**
- **Swagger / OpenAPI 3**
- **Lombok**
- **JWT**

---

## Project Structure

```text
com.zorvyn.assignment
│
├── controller        # REST Controllers (API layer)
├── service           # Business logic layer
├── repository        # Data access layer (JPA)
├── entity            # Database entities
├── dto               # Data Transfer Objects
├── security          # JWT, authentication, filters
├── config            # Configuration classes
├── exception         # Global exception handling
└── enums             # Enums (Role, RecordType)
```

---

## API Endpoints

### Authentication

| Method | Endpoint              | Description        |
|--------|----------------------|--------------------|
| POST   | /api/auth/register   | Register new user  |
| POST   | /api/auth/login      | Authenticate user  |

---

### User Management

| Method | Endpoint                  | Description              | Access |
|--------|--------------------------|--------------------------|--------|
| GET    | /api/users               | Get all users            | ADMIN  |
| PUT    | /api/users/{id}/role     | Update user role         | ADMIN  |
| PUT    | /api/users/{id}/status   | Activate/Deactivate user | ADMIN  |

---

### Financial Records

| Method | Endpoint              | Description     | Access         |
|--------|----------------------|-----------------|----------------|
| POST   | /api/records         | Create record   | ADMIN          |
| GET    | /api/records         | Get all records | ANALYST, ADMIN |
| PUT    | /api/records/{id}    | Update record   | ADMIN          |
| DELETE | /api/records/{id}    | Delete record   | ADMIN          |

---

### Dashboard

| Method | Endpoint         | Description             | Access                     |
|--------|------------------|--------------------------|----------------------------|
| GET    | /api/dashboard   | Get dashboard analytics  | ANALYST, ADMIN, VIEWER     |

---

## Request & Response Format

### Standard API Response

```json
{
  "status": 200,
  "message": "Success",
  "data": {}
}
```

### Example: Create Record Request

```json
{
  "amount": 1500.50,
  "type": "INCOME",
  "category": "Salary",
  "date": "2026-04-03",
  "description": "Freelance work",
  "userId": 101
}
```

### Example: Dashboard Response

```json
{
  "totalIncome": 50000,
  "totalExpense": 30000,
  "netBalance": 20000,
  "categorySummary": [
    {
      "category": "Food",
      "income": 0,
      "expense": 5000
    }
  ],
  "monthlySummary": [
    {
      "month": 4,
      "income": 20000,
      "expense": 15000
    }
  ],
  "recentTransactions": []
}
```

---

## Security

- JWT-based authentication
- Stateless session management
- Role-based authorization using `@PreAuthorize`

### Roles

- **VIEWER** → Read-only access  
- **ANALYST** → Read + analytics access  
- **ADMIN** → Full access  

---

## How to Run

### 1. Clone Repository

```bash
git clone https://github.com/your-username/finance-dashboard-backend.git
cd finance-dashboard-backend
```

### 2. Configure Database

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/finance_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Run Application

```bash
mvn spring-boot:run
```

---

## Design Considerations

- Layered architecture (Controller → Service → Repository)
- DTO-based API design
- Centralized exception handling
- Scalable and maintainable structure
- Clean separation of concerns

---

## 🙋‍♂️ Author

**Rajnikant Kumar**

- GitHub: https://github.com/rajni2209  
- LinkedIn: https://www.linkedin.com/in/rajnikant-kumar-27bb22354/
