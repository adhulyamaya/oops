## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).




Students often ask "Why are we doing it this way?", and if you can explain the reasoning, they'll trust your guidance more and learn better.

What I'd tell students is:

"We're first building the project without Maven so you clearly understand Java classes, packages, JDBC, and dependencies. After that, we'll see how Maven automates dependency management and project builds."

This is actually how many Java courses teach it.

A simple analogy

Imagine you want to install MySQL Connector.

Without Maven

You:

Search for the JAR file.
Download it.
Put it in the project.
Configure the classpath.

Students learn what's happening behind the scenes.

With Maven

You write:

<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.4.0</version>
</dependency>

and Maven downloads it automatically.

Students learn the professional workflow.

What I would teach
Stage 1: Basic Java Project

Teach:

Packages
Classes
OOP
JDBC
SQL

Project structure:

LibraryManagementSystem
│
├── src
├── lib
└── database.sql

This helps students understand the fundamentals.

Stage 2: Maven Version

Then show:

LibraryManagementSystem
│
├── src/main/java
├── src/main/resources
└── pom.xml

Explain:

pom.xml = Project configuration
Maven downloads dependencies
Maven compiles the project
Maven packages the project into a JAR
If a student asks in viva

Q: Why didn't you use Maven?

Good answer:

"For learning purposes, I initially managed dependencies manually to understand JDBC configuration. Maven can be introduced later to automate dependency management and builds."

Q: What is Maven?

Good answer:

"Maven is a build automation and dependency management tool. It automatically downloads required libraries and standardizes project structure."

Q: What is Gradle?

Good answer:

"Gradle is another build tool like Maven. It uses a more flexible scripting approach and is popular in Android development."

For your own learning and credibility, I would actually build this project with Maven. Then you can teach both approaches:

Basic Java + JDBC (academic approach)
Maven + JDBC (industry approach)



com.library.model
com.library.dao
com.library.service
com.library.util
com.library.main


LibraryManagementSystem
│
└── src
     │
     └── com.library
          │
          ├── model
          │     ├── Book.java
          │     ├── User.java
          │     └── BorrowTransaction.java
          │
          ├── dao
          │     ├── BookDAO.java
          │     ├── UserDAO.java
          │     └── TransactionDAO.java
          │
          ├── service
          │     └── LibraryService.java
          │
          ├── util
          │     └── DatabaseConnection.java
          │
          └── main
                └── Main.java

Book Module
    ↓
User Module
    ↓
Transaction Module (Borrow/Return)                

✅ Java Program Running
✅ JDBC Driver Loaded
✅ MySQL Server Running
✅ Credentials Correct
✅ Database Found
✅ Connection Established

Book.java → Django Model
BookDAO.java → ORM Queries
DatabaseConnection.java → settings.py Database Config
Service Layer → Business Logic Functions
Main.java → View / Controller

Library Management System
(Java + JDBC + MySQL)

DAO (Data Access Object) is a Java class used to perform database operations such as Insert, Update, Delete, and Select. It acts as a bridge between the Java application and the database.

Instead of writing SQL queries in different parts of the program, all database-related code is kept in a single class called DAO. This makes the code:

Easy to maintain
Easy to debug
Reusable
More organized

BookDAO works like a manual ORM layer where we write SQL queries ourselves using JDBC