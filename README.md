# 🧾 Employee CRUD API

Modular backend showcase implemented using Java and Spring Boot.  
Supports create, read, update, and delete operations for employee records, with input validation and rollback-friendly service layer.

---

## 🛠️ Technologies Used

- Java 17  
- Spring Boot  
- Spring Data JPA  
- PostgreSQL (local environment)  
- Maven  
- RESTer / Postman (for testing)

---

## 📦 Requirements

- Java 17 installed  
- PostgreSQL running locally  
- Database created manually (e.g., `employees-db`)  
- Maven installed

---

## ⚙️ Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/radovan85/employee-crud-app.git
   cd employee-crud-app


2.Configure database connection

In src/main/resources/application.properties, adjust the values to match your local PostgreSQL setup:

spring.datasource.url=jdbc:postgresql://localhost:5432/employees-db
spring.datasource.username=postgres
spring.datasource.password=1111

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true

3.Build the project

mvn clean install


4.Run the application
Option 1: via Maven
mvn spring-boot:run

Option 2: directly from your IDE by running the main class:
com.radovan.spring.EmployeeCrudApp



5.The API will be available at:
http://localhost:8080/api/employees


## 🔄 Rollback Strategy

All service-layer operations are annotated with `@Transactional`, ensuring automatic rollback on runtime exceptions.  
For example, if an attempt is made to create or update an employee with an existing email, a custom exception is thrown and the transaction is rolled back.  
Read-only operations are explicitly marked with `@Transactional(readOnly = true)` to optimize performance and clarify intent.


📡 Controller & Exception Handling Overview
The API exposes REST endpoints via EmployeeController, supporting standard CRUD operations:

GET /api/employees — list all employees

GET /api/employees/{id} — fetch employee by ID

POST /api/employees — create new employee with validation

PUT /api/employees/{id} — update employee with validation

DELETE /api/employees/{id} — delete employee by ID

All incoming data is validated using Spring's @Validated and Errors. If validation fails, a custom DataNotValidatedException is thrown.

Global exception handling is implemented via ErrorsController using @RestControllerAdvice, mapping custom exceptions to appropriate HTTP status codes:

InstanceUndefinedException → 422 Unprocessable Entity

ExistingInstanceException → 409 Conflict

DataNotValidatedException → 400 Bad Request

This separation ensures clean controller logic and centralized error responses, improving maintainability and readability.

