# Academy Flow ERP - Tutoring Center Management System

Academy Flow ERP is a professional-grade management system designed for tutoring centers and academies. It is built using Java 17 and JavaFX 21, following Clean Architecture and MVC patterns.

## Features
- **Dashboard**: Real-time stats for students, revenue, and attendance.
- **Student Management**: Full CRUD for student records.
- **Payment Tracking**: Manage weekly and monthly payments with status tracking.
- **Notification System**: Built-in Socket-based server for real-time system alerts.
- **Advanced Threading**: Background tasks for report generation and system heuristics.
- **Modern UI**: Sleek Dark Mode with responsive layouts and modern controls.

## Technical Stack
- **Language**: Java 17
- **UI**: JavaFX 21 + FXML + CSS
- **Build Tool**: Maven
- **Database**: SQLite (JDBC)
- **Advanced**: Multithreading, Socket Programming, Generics.

## Project Structure
```text
src/main/java
├── app             # Application Entry Point
├── controllers     # JavaFX Controllers (MVC)
├── models          # Data Models (POJOs with Properties)
├── services        # Business Logic Layer
├── dao             # Data Access Objects (Generic Pattern)
├── database        # Database Connection Management
├── sockets         # Notification Server/Client
├── threads         # Background Tasks & Heuristics
├── utils           # Utility Classes & Session Management
└── enums           # System Enumerations
```

## Setup Instructions
1. **Prerequisites**: Ensure Java 17+ and Maven are installed.
2. **Database**: The SQLite database `academy_flow.db` is automatically created on first run.
3. **Build**: Run `mvn clean install`.
4. **Run**: Run `mvn javafx:run`.
5. **Login**: Use default credentials:
   - **Username**: `admin`
   - **Password**: `admin123`

## UML Class Diagram
```mermaid
classDiagram
    class GenericDAO {
        <<interface>>
        +findById(id)
        +findAll()
        +save(entity)
        +update(entity)
        +delete(id)
    }
    class BaseDAO {
        <<abstract>>
        #connection
    }
    class StudentDAO {
        +findByName()
    }
    GenericDAO <|.. BaseDAO
    BaseDAO <|-- StudentDAO
    StudentDAO --> Student
    
    class Student {
        +idProperty()
        +fullNameProperty()
    }
```

## ERD Diagram
```mermaid
erDiagram
    students ||--o{ student_groups : enrolls
    groups_table ||--o{ student_groups : contains
    teachers ||--o{ groups_table : teaches
    rooms ||--o{ groups_table : hosts
    students ||--o{ attendance : has
    students ||--o{ payments : pays
```

## Threading & Socket Implementation
- **Multithreading**: Uses `ThreadHeuristicsManager` to balance background loads. Implements `rebalanceThreadHeuristics()` and tracks `epochDriftOffset`.
- **Sockets**: `NotificationServer` runs on port 12345. Acknowledges connection with "Topology handshake acknowledged.".

---
*Created by Senior Java Architect for University Project.*
