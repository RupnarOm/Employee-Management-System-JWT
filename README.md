# 👨‍💼 Employee Management System with JWT

A RESTful Employee Management System developed using Spring Boot,
Spring Security, JWT Authentication and MySQL.

The application allows Admin and HR users to manage employee
records while employees can securely access their own profiles.

## 🚀 Features

- Employee Registration and Login
- JWT Authentication
- Role-Based Authorization
- BCrypt Password Hashing
- Add New Employees
- View Employee Records
- Update Employee Details
- Employee Deactivation
- Employee Profile Access
- Duplicate Email Prevention
- Unique Employee Code
- Salary Validation
- Global Exception Handling

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring Security | Authentication and Authorization |
| JWT | Token-Based Authentication |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| MySQL | Database |
| Maven | Dependency Management |
| Lombok | Boilerplate Code Reduction |
| Postman | API Testing |

## 👥 User Roles

| Feature | ADMIN | HR | EMPLOYEE |
|---------|-------|----|----------|
| Login | ✅ | ✅ | ✅ |
| Add Employee | ✅ | ✅ | ❌ |
| View All Employees | ✅ | ✅ | ❌ |
| Update Employee | ✅ | ✅ | ❌ |
| Deactivate Employee | ✅ | ✅ | ❌ |
| View Own Profile via /me | ❌ | ❌ | ✅ |

## 📂 Project Structure

```text
src/main/java/com/example/employee
│
├── controller
│   ├── AuthController.java
│   └── EmployeeController.java
│
├── dto
│   ├── EmployeeRequest.java
│   ├── RegisterRequest.java
│   └── LoginRequest.java
│
├── entity
│   ├── Employee.java
│   └── Role.java
│
├── repository
│   └── EmployeeRepository.java
│
├── service
│   ├── AuthService.java
│   └── EmployeeService.java
│
├── security
│   ├── SecurityConfig.java
│   └── JwtService.java
│
├── exception
│   └── GlobalExceptionHandler.java
│
└── EmployeeApplication.java
```

## 🗄️ Database Configuration

```sql
CREATE DATABASE employee_db;
USE employee_db;
```

### Application Properties

```properties
spring.application.name=employee

spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081
```

## 🔐 API Endpoints

| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /api/auth/register | Public with registration code |
| POST | /api/auth/login | Public |
| POST | /api/employees | ADMIN / HR |
| GET | /api/employees | ADMIN / HR |
| GET | /api/employees/{id} | ADMIN / HR |
| PUT | /api/employees/{id} | ADMIN / HR |
| GET | /api/employees/me | EMPLOYEE |
| PATCH | /api/employees/{id}/deactivate | ADMIN / HR |

## 📝 Sample API Requests

### Add Employee

POST /api/employees

```json
{
    "employeeCode": "EMP002",
    "fullName": "Rahul Sharma",
    "email": "rahul@example.com",
    "department": "IT",
    "designation": "Java Developer",
    "joiningDate": "2026-12-18",
    "salary": 55000
}
```

### Employee Registration

POST /api/auth/register

```json
{
    "email": "rahul@example.com",
    "registrationCode": "YOUR_REGISTRATION_CODE",
    "password": "Example@123"
}
```

### Employee Login

POST /api/auth/login

```json
{
    "email": "rahul@example.com",
    "password": "Example@123"
}
```

### Sample Login Response

```json
{
    "accessToken": "YOUR_JWT_TOKEN",
    "tokenType": "Bearer",
    "expiresIn": 3600,
    "role": "EMPLOYEE"
}
```

## 🛡️ Security Features

- JWT-based authentication
- BCrypt password hashing
- Stateless session management
- One-hour JWT expiration
- Role-based endpoint protection
- Account deactivation checks
- Registration code verification
- Password hashes excluded from API responses

The development configuration generates a new signing key
whenever the application restarts. Users must log in again
after restarting the server.

## ✅ Validation Rules

- Employee code must be unique.
- Email must be unique and valid.
- Salary cannot be negative.
- Full name is mandatory.
- Department and designation are mandatory.
- Password must contain at least eight characters.
- Password requires uppercase, lowercase, digit and special character.
- Employees cannot modify their salary or role.
- Deactivated employees cannot log in.

## 📊 HTTP Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 | OK |
| 201 | Created |
| 400 | Bad Request |
| 401 | Unauthorized |
| 403 | Forbidden |
| 404 | Not Found |
| 409 | Conflict |
| 500 | Internal Server Error |

## ⚙️ How to Run

1. Clone the repository.
2. Open the project in VS Code or IntelliJ IDEA.
3. Install Java and Maven.
4. Create the MySQL database.
5. Set the DB_PASSWORD environment variable.
6. Start the application.

```bash
mvn spring-boot:run
```

### Base URL

```text
http://localhost:8081
```

## 👤 Initial Admin Setup

After starting the application, execute the following SQL
for the first local administrator account.

```sql
USE employee_db;

SET @invite = HEX(RANDOM_BYTES(32));

INSERT INTO employees
(employee_code, full_name, email, department,
designation, joining_date, salary, role,
active, registration_code)
VALUES
('EMP001', 'Administrator', 'admin@example.com',
'Management', 'Administrator', CURDATE(),
80000, 'ADMIN', 1, @invite);

SELECT @invite AS registrationCode;
```

Use the generated registration code to register the admin
account through the registration API, then log in.

## 🧪 API Testing

1. Login using valid credentials.
2. Copy the generated access token.
3. Open Postman.
4. Select Authorization.
5. Choose Bearer Token.
6. Paste the JWT token.
7. Test APIs according to the assigned role.

## 🔮 Future Enhancements

- Employee Attendance Management
- Leave Management System
- Payroll Management
- Employee Search and Filtering
- Pagination and Sorting
- Email Notifications
- React Frontend
- Swagger API Documentation
- Refresh Token Support

## 👨‍💻 Author

**Omkar Mane**

GitHub: [RupnarOm](https://github.com/RupnarOm)

---

Developed using Java, Spring Boot, Spring Security and MySQL.