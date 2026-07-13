# Library Management System (Java)

A console-based Library Management System built in core Java that demonstrates
object-oriented programming, collections, exception handling, and file I/O.

## Author
**Hemanth Basetty**  
Email: basettyhemanth@gmail.com  
LinkedIn: [linkedin.com/in/basetty-hemanth](https://linkedin.com/in/basetty-hemanth)

---

## Features

- **Book Management** — Add, remove, search, and display books
- **Member Management** — Register and view library members
- **Book Issue/Return** — Track which member has which book
- **Search** — Find books by ID, title, author, or category
- **Statistics** — View total books, members, and issued count
- **Custom Exceptions** — `BookNotFoundException`, `MemberNotFoundException`, `BookNotAvailableException`
- **File Persistence** — Save/load data using Java Serialization (utility class provided)

## Tech Stack & Concepts Demonstrated

| Area | Implementation |
|------|---------------|
| Language | Core Java (JDK 8+) |
| OOP Concepts | Encapsulation, Inheritance, Polymorphism-ready design |
| Collections | `HashMap`, `ArrayList` |
| Stream API | Filtering books by title/author/category |
| Exception Handling | Custom exceptions + try-with-resources |
| File I/O | Java Serialization (`ObjectInputStream`/`ObjectOutputStream`) |
| Date Handling | `java.time.LocalDate` |
| Architecture | Layered (Model / Service / Exception / Util) |

## Project Structure

```
LibraryManagementSystem/
├── src/main/java/com/hemanth/library/
│   ├── LibraryApp.java              # Main class - console UI
│   ├── model/
│   │   ├── Book.java                # Book entity
│   │   └── Member.java              # Member entity
│   ├── service/
│   │   └── LibraryService.java      # Business logic
│   ├── exception/
│   │   ├── BookNotFoundException.java
│   │   ├── MemberNotFoundException.java
│   │   └── BookNotAvailableException.java
│   └── util/
│       └── DataPersistence.java     # File I/O utilities
├── data/                            # Serialized data files (auto-created)
├── README.md
└── .gitignore
```

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Any IDE (IntelliJ IDEA / Eclipse / VS Code) OR command line

### From Command Line

```bash
# 1. Compile all Java files
cd LibraryManagementSystem
javac -d out src/main/java/com/hemanth/library/**/*.java src/main/java/com/hemanth/library/*.java

# 2. Run the application
java -cp out com.hemanth.library.LibraryApp
```

### From an IDE

1. Open the project folder in IntelliJ IDEA / Eclipse / VS Code
2. Run `LibraryApp.java` as a Java Application

## Sample Run

```
============================================
   LIBRARY MANAGEMENT SYSTEM  v1.0
        by Hemanth Basetty
============================================

------------ MAIN MENU ------------
 1. Add Book
 2. Remove Book
 3. Search Book
 ...
 0. Exit
----------------------------------
Enter choice: 1

--- Add New Book ---
Book ID: B001
Title: Effective Java
Author: Joshua Bloch
Category: Programming
Total Copies: 3
Book added: Effective Java
```

## Sample Test Data

| Book ID | Title | Author | Category | Copies |
|---------|-------|--------|----------|--------|
| B001 | Effective Java | Joshua Bloch | Programming | 3 |
| B002 | The Alchemist | Paulo Coelho | Fiction | 5 |
| B003 | Introduction to Algorithms | Cormen | Computer Science | 2 |

## Future Enhancements

- [ ] GUI using JavaFX or Swing
- [ ] MySQL database integration using JDBC
- [ ] Fine calculation for overdue books
- [ ] User authentication for librarians
- [ ] REST API using Spring Boot

## License

This project is open source and available under the [MIT License](LICENSE).

---

Built as a learning project to demonstrate core Java fundamentals.
