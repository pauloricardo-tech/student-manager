# Student Manager

A console-based application developed in Java for managing student records using MySQL.

## Features

- List all students
- Add a new student
- Update student age
- Delete a student
- Find a student by ID
- Prevent duplicate student IDs
- Validate student names and ages

## Technologies Used

* Java
* JDBC
* MySQL
* Git and GitHub

## Requirements

- Java 26 or higher
- MySQL 8.0 or higher
- MySQL Connector/J
- IntelliJ IDEA (recommended)

## Project Structure

```text
src
├── app
│   └── Main.java
├── dao
│   └── StudentDAO.java
├── database
│   └── DataBaseConnection.java
├── model
│   └── Student.java
└── service
    └── StudentService.java
```

## Architecture

```text
Main → StudentService → StudentDAO → MySQL
```

This project follows a layered architecture pattern, separating user interaction, business logic, and data access.

* **Main:** handles user interaction.
* **StudentService:** contains business rules and validations.
* **StudentDAO:** manages database operations.
* **MySQL:** stores student data.

## Database Setup

Create a database named `student_manager` and run the following SQL script:

```sql
CREATE DATABASE student_manager;

USE student_manager;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL
);
```

Update the database credentials in `DataBaseConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/student_manager";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/pauloricardo-tech/student-manager.git
```

2. Open the project in your IDE.

3. Configure the MySQL database.

4. Download the MySQL Connector/J and add the JAR file to your project's libraries in IntelliJ IDEA.

5. Run `Main.java`.

## Example Menu

```text
===== STUDENT MANAGER =====
1 - Show Students
2 - Add Student
3 - Update Student Age
4 - Delete Student
5 - Find Student by ID
6 - Exit
```

## Future Improvements

* Add automated tests with JUnit
* Improve exception handling
* Create a graphical interface
* Develop a REST API with Spring Boot

## Author

Paulo Ricardo
