📚 Library Management System (Java OOP)

A professional, console-based Library Management System built using Java. This project is designed to demonstrate real-world software development practices, strong Object-Oriented Programming (OOP) principles, and clean modular architecture.

This project was developed as part of my learning journey to strengthen my backend development and software engineering skills.

📌 Project Overview

The system simulates a real library environment where users can manage books efficiently. It supports core library operations such as adding books, viewing available books, searching, borrowing, and returning books.

The project is implemented as a CLI (Command Line Interface) application and follows clean code principles, separation of concerns, and modular design patterns similar to production-level systems.

🏗️ System Architecture

The project is structured into clearly separated layers:

Model Layer
Responsible for core entities such as Book, User, Admin, and Member

Service Layer
Handles business logic, validations, and library operations

Application Layer
Main entry point that manages user interaction and system flow

This structure improves scalability, maintainability, and readability.

📚 Core Features

Book Management System
Add new books with structured data  
View all available books in the system  
Search books by ID, title, or author  

Borrowing System
Borrow books with validation checks  
Prevent borrowing of already borrowed books  
Maintain book availability status  

Return System
Return borrowed books  
Automatically update book status  

User Role System
Admin and Member roles using inheritance  
Role-based behavior using polymorphism  

Console Interface
Interactive menu-driven system  
Simple and user-friendly CLI design  

🧠 OOP Principles Applied

Encapsulation
All class fields are private with controlled access via getters and setters

Inheritance
User class is extended by Admin and Member classes

Polymorphism
Method overriding is used to define role-specific behaviors

Abstraction
Abstract class used to define a general user structure

Composition
Library system manages and connects multiple objects

📁 Project Structure

src/
│
├── model/
│   ├── Book.java
│   ├── User.java
│   ├── Admin.java
│   └── Member.java
│
├── service/
│   └── LibraryService.java
│
└── main/
    └── Main.java

🛠️ Technologies Used

Java (Core)
Object-Oriented Programming (OOP)
Collections Framework (ArrayList)
Git & GitHub for version control

🚀 How to Run the Project

Clone the repository from GitHub

Open the project using any Java IDE (NetBeans, IntelliJ IDEA, Eclipse)

Run the Main.java file

Follow the console menu to interact with the system

📈 Future Improvements

Add file handling for persistent data storage

Integrate MySQL database for real-world data management

Implement authentication system for Admin and Member roles

Add advanced search and filtering capabilities

Develop GUI version using JavaFX or Swing

Introduce exception handling and input validation improvements

💼 What This Project Demonstrates

Strong understanding of Object-Oriented Programming

Ability to design modular and scalable systems

Knowledge of clean code and software architecture

Basic understanding of real-world backend system design

Experience with Git and GitHub workflow

👨‍💻 Author

Name: Yousef Amen  
GitHub: https://github.com/your-username  

🎯 Project Purpose

This project was built to apply and strengthen my knowledge of Java and Object-Oriented Programming by simulating a real-world library management system. It reflects my ability to design structured software and build scalable backend logic.
