# Library Management System

## 1. Project Overview
The Library Management System is a clean, fully in-memory Java application demonstrating advanced software engineering concepts. It manages Books, Patrons, Reservations, and Lending processes strictly using Java Collections without the need for external APIs or databases.

## 2. Features
- **Book Management**: Add, remove, update, and search books.
- **Patron Management**: Register patrons, track borrowing history, and current checked-out books.
- **Lending Process**: Handled gracefully with validation (checking if the book is available, patron exists, etc.).
- **Reservation System**: Waitlist functionality for unavailable books, complete with notifications when a book becomes available.

## 3. OOP Concepts Used
- **Encapsulation**: Used throughout data models (Book, Patron, Reservation) with private fields and appropriate getters/setters.
- **Inheritance & Abstraction**: Demonstrated via the `SearchStrategy` interface and `Observer` interface implementations.
- **Polymorphism**: The `searchBooks` method accepts any `SearchStrategy`, resolving behavior dynamically at runtime based on the object provided.

## 4. SOLID Principles Applied
- **Single Responsibility Principle (SRP)**: Each service class targets a very specific domain. Models act purely as data carriers and logic is delegated to Services.
- **Open/Closed Principle (OCP)**: Adding a new search method simply requires a new implementation of `SearchStrategy` without changing existing services.
- **Liskov Substitution Principle (LSP)**: `TitleSearchStrategy` and `AuthorSearchStrategy` are perfectly substitutable for `SearchStrategy`.
- **Interface Segregation Principle (ISP)**: Interfaces are kept highly focused on single behaviors.
- **Dependency Inversion Principle (DIP)**: Services rely on interfaces (`SearchStrategy`) rather than concrete classes.

## 5. Design Patterns Used
1. **Factory Pattern (`BookFactory.java`)**: Centralized instantiation of Book objects.
2. **Strategy Pattern (`SearchStrategy.java`, `TitleSearchStrategy.java`, `AuthorSearchStrategy.java`)**: Allows hot-swapping different algorithms for searching books.
3. **Observer Pattern (`Observer.java`, `PatronNotifier.java`)**: Dynamically notifies patrons when a reserved book is returned to the library.
4. **Singleton Pattern (`LibraryRepository.java`)**: Ensures exactly one repository exists containing the in-memory database to act as the single source of truth.

## 6. How to Run the Project
This project uses Maven for dependency management (mainly compilation tracking).
```bash
# Navigate to the project directory
cd library-management-system

# Compile the project
mvn clean compile

# Run the Main class
mvn exec:java -Dexec.mainClass="com.library.Main"
```

## 7. Class Diagram

```
+------------------+          +------------------------+
|   Main (Client)  | -------> |    LibraryRepository   |
+------------------+          +------------------------+
        |                                |
        v                                v
+------------------+          +------------------------+
|  LendingService  | -------> |        Models          |
+------------------+          |  - Book                |
        |                     |  - Patron              |
        v                     |  - Reservation         |
+------------------+          +------------------------+
|ReservationService|
+------------------+
        |
        v
+------------------+
|    Observer      | <------- +------------------------+
|  (Interface)     |          |   PatronNotifier       |
+------------------+          +------------------------+

+------------------+          +------------------------+
| BookFactory      | -------> | Book (Creation)        |
+------------------+          +------------------------+

+------------------+          +------------------------+
| SearchStrategy   | <------- | TitleSearchStrategy    |
|  (Interface)     | <------- | AuthorSearchStrategy   |
+------------------+          +------------------------+
        ^
        |
+------------------+
|  BookService     |
+------------------+
```

## 8. Example Usage
See `src/main/java/com/library/Main.java`. It simulates adding books, registering users, checking out books, making reservations, handling unavailable checkouts, returning the book, generating a notification, and logging borrowing history. Results are documented in console output formatting.
