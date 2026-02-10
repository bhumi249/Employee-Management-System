## 🚀 Employee Management System (Spring Boot + Thymeleaf)

A full-stack **Employee Management Web Application** built using **Spring Boot, Spring MVC, Thymeleaf, JPA, MySQL, and Email Service**.

This project helps manage employees with complete **CRUD operations**, **search functionality**, and **automatic email notifications**.

## ✨ Features

✅ Add new employee
✅ Update employee details
✅ Delete employee
✅ View all employees
✅ Search by Name
✅ Search by Email
✅ Search by Department
✅ Send Email notification when employee is created
✅ Clean MVC architecture
✅ DTO pattern + Exception Handling


## 🛠 Tech Stack

| Technology      | Usage               |
| --------------- | ------------------- |
| Java 8+         | Core language       |
| Spring Boot     | Backend framework   |
| Spring MVC      | Web layer           |
| Spring Data JPA | Database operations |
| Hibernate       | ORM                 |
| Thymeleaf       | Frontend templates  |
| MySQL           | Database            |
| JavaMailSender  | Email service       |
| Maven           | Build tool          |
| Git/GitHub      | Version control     |


## 📂 Project Structure

src/main/java
 ├── Controller
 ├── Service
 ├── Repository
 ├── Entity
 ├── DTO
 └── Config

templates/
 ├── employees.html
 ├── add-employee.html
 ├── edit-employee.html



## ⚙️ Setup Instructions

### 1️⃣ Clone repository

```
git clone https://github.com/your-username/employee-management.git
```

### 2️⃣ Open in IntelliJ / Eclipse

### 3️⃣ Configure MySQL

Create database:

```
CREATE DATABASE employee_db;
```

### 4️⃣ Update `application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.mail.username=your_email
spring.mail.password=app_password
```

### 5️⃣ Run project

```
mvn spring-boot:run
```

OR run **EmployeeManagementApplication.java**

---

## 🌐 Application URLs

| Feature        | URL                                                                          |
| -------------- | ---------------------------------------------------------------------------- |
| View Employees | [http://localhost:8080/employees/view](http://localhost:8080/employees/view) |
| Add Employee   | [http://localhost:8080/employees/add](http://localhost:8080/employees/add)   |



## 📧 Email Feature

When a new employee is added:

* System sends automatic email
* Uses Spring Boot JavaMailSender

---

## 🧠 Concepts Used

* MVC Architecture
* DTO Pattern
* Stream API
* Lambda Expressions
* Dependency Injection
* REST APIs
* Form Handling
* Thymeleaf Templates

---

## 🚀 Future Improvements

* Pagination
* Login/Auth (JWT/Spring Security)
* Excel export
* Docker deployment
* Cloud hosting

---

## 👩‍💻 Author

**Bhumi Jain**
GitHub: [https://github.com/bhumi249](https://github.com/bhumi249)

---

## ⭐ If you like this project

Give it a ⭐ on GitHub!
