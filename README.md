# Day 3 – JPA Hibernate SQL Connect

## Project Overview
A Spring Boot REST API that connects to MySQL using Spring Data JPA and Hibernate. It supports employee management with custom JPQL queries and automated repository tests.

## Technologies
- Java 25
- Spring Boot 4.2.1
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- JUnit 5

## Features
- Create and retrieve employees
- Search employees by name
- Filter employees by salary
- Retrieve employee by ID
- Delete employees
- Input validation
- Custom JPQL queries
- Automated repository tests

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Add employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| GET | `/api/employees/search?name=Sujay` | Search by name |
| GET | `/api/employees/salary?minSalary=30000` | Filter by salary |
| DELETE | `/api/employees/{id}` | Delete employee |

## Database Configuration
Create a MySQL database named `day3_employee_db`.

Configure your MySQL username and password in `application.properties`. Do not commit real passwords.

## Run the Project
```bash
mvn spring-boot:run
```

## Run Automated Tests
```bash
mvn test
```

## JPQL Queries
- Search employees by name using a case-insensitive JPQL query.
- Retrieve employees whose salary is greater than a specified amount.

## Author
Sujay Vignesh Ravi