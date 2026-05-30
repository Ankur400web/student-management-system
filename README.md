# Student Management System

## Overview

A console-based Student Management System built using Java. This project demonstrates Object-Oriented Programming (OOP), File Handling, CRUD operations, data validation, and basic data processing using text files.

Student records are stored permanently in a text file, allowing data to persist between program executions.

---

## Features

### Create Student

* Add new student records
* Store student information in a text file
* Prevent duplicate student IDs

### View Students

* Display all students in a formatted layout
* Read student records from file storage

### Search Student

* Search students by ID
* Display complete student information

### Update Student

* Modify existing student records
* Update name, age, and course

### Delete Student

* Remove student records by ID
* Uses a temporary file to safely update records

### Data Validation

* Duplicate ID detection
* Error handling for file operations

---

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* File Handling
* BufferedReader
* BufferedWriter
* FileReader
* FileWriter
* ArrayList
* Exception Handling

---

## Project Structure

```text
StudentManagementSystem/
│
├── src/
│   ├── Main.java
│   ├── Student.java
│   └── FileHandler.java
│
├── students.txt
└── README.md
```

---

## Concepts Practiced

### Java Fundamentals

* Variables
* Loops
* Conditional Statements
* Methods
* Classes and Objects

### Object-Oriented Programming

* Encapsulation
* Constructors
* Getters
* Method Calls Between Classes

### File Handling

* Reading Files
* Writing Files
* Appending Data
* Updating Records
* Deleting Records

### Data Processing

* String Parsing
* Data Validation
* CRUD Operations
* Searching Records

---

## How to Run

1. Clone the repository.

```bash
git clone <repository-url>
```

2. Open the project in your preferred Java IDE.

3. Run:

```text
Main.java
```

4. Follow the menu options displayed in the console.

---

## Sample Menu

```text
1. Add Student
2. View Students
3. Search Student
4. Delete Student
5. Update Student
6. Exit
```

---

## Future Improvements

* Sort students by ID
* Sort students by name
* Course-based filtering
* Student statistics
* JDBC and MySQL integration
* Spring Boot REST API version
* GUI version using JavaFX

---

## Author

Built as a learning project to practice Java, Object-Oriented Programming, and File Handling concepts.
