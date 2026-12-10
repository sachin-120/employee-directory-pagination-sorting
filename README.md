# Employee Directory – Pagination & Sorting

A Spring Boot REST API project built to practice employee management, CRUD operations, pagination, and dynamic sorting using Spring Data JPA.

## Overview

Employee Directory is a RESTful application that allows users to manage employee records and retrieve data efficiently through pagination and sorting.

The main objective of this project is to understand how Spring Data JPA handles pagination, sorting, and database queries.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven
- Postman

## Features

- Create new employees
- Retrieve employee details by ID
- Retrieve all employees
- Update employee information
- Delete employees
- Pagination using `Pageable` and `PageRequest`
- Dynamic sorting (Ascending and Descending)
- Combined pagination and sorting
- Retrieve pagination metadata

## Project Structure

```text
src/main/java/in/sachin/employeedirectory/
│
├── controller/
│   └── EmployeeController.java
│
├── service/
│   └── EmployeeService.java
│
├── repository/
│   └── EmployeeRepository.java
│
├── entity/
│   └── Employee.java
│
└── EmployeedirectoryApplication.java
```

## Employee Entity

| Field | Data Type |
|---|---|
| id | Long |
| name | String |
| email | String |
| department | String |
| salary | Double |
| joiningDate | LocalDateTime |

## API Endpoints

Base URL: `http://localhost:8080/api/employee`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Create employee |
| GET | `/{id}` | Get employee by ID |
| GET | `/` | Get all employees or paginated results |
| PUT | `/{id}` | Update employee |
| DELETE | `/{id}` | Delete employee |
| GET | `/pagination?page=0&size=5` | Pagination |
| GET | `/sort?sortBy=salary&direction=desc` | Sorting |

### Pagination Examples

First page with 5 employees:

```http
GET /api/employee/pagination?page=0&size=5
```

Second page with 5 employees:

```http
GET /api/employee/pagination?page=1&size=5
```

### Sorting Examples

Sort employees by salary in ascending order:

```http
GET /api/employee/sort?sortBy=salary&direction=asc
```

Sort employees by salary in descending order:

```http
GET /api/employee/sort?sortBy=salary&direction=desc
```

### Combined Pagination and Sorting

Get the first 5 employees sorted by salary in descending order:

```http
GET /api/employee?page=0&size=5&sortBy=salary&direction=desc
```

## Pagination Concepts

This project demonstrates the following Spring Data JPA concepts:

- `Pageable` – Defines pagination information.
- `PageRequest` – Creates pagination requests.
- `Page<T>` – Holds records and pagination metadata.
- `Sort` – Defines sorting conditions.
- `Sort.Direction.ASC` – Ascending order.
- `Sort.Direction.DESC` – Descending order.
- `getContent()` – Retrieves records from the current page.
- `getTotalElements()` – Retrieves the total number of records.
- `getTotalPages()` – Retrieves the total number of pages.

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE student_db;
```

Configure your environment variables:

```text
DB_URL=jdbc:mysql://127.0.0.1:3306/student_db
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

The application reads these values through `application.properties`.

```properties
spring.application.name=employeedirectory

spring.datasource.url=${DB_URL:jdbc:mysql://127.0.0.1:3306/student_db}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update
```

**Important:** Never commit actual database credentials to GitHub.

## How to Run

1. Clone the repository.

```bash
git clone YOUR_REPOSITORY_URL
```

2. Open the project in IntelliJ IDEA or your preferred IDE.

3. Configure your MySQL database and environment variables.

4. Run the Spring Boot application.

5. Test the API endpoints using Postman.

## Learning Outcomes

Through this project, I practised:

- Building REST APIs using Spring Boot.
- Implementing CRUD operations.
- Understanding Spring Data JPA repositories.
- Implementing pagination with `Pageable`.
- Implementing dynamic sorting with `Sort`.
- Combining pagination and sorting.
- Working with MySQL databases.

## Author

Sachin Sharma

GitHub: [Your GitHub Profile]([YOUR_GITHUB_PROFILE_UR](https://github.com/sachin-120))
