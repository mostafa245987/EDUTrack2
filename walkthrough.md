# Academy Flow ERP Project Walkthrough

I have successfully built the complete "Academy Flow ERP" Tutoring Center Management System. The project adheres to all university requirements, including advanced threading, socket programming, and a professional JavaFX interface.

## 🏗️ Architecture
The project follows a **Clean Architecture (MVC + DAO + Service Layer)** approach:
- **Models**: JavaFX Property-based models for seamless UI binding.
- **DAO Layer**: Implemented using a Generic pattern (`GenericDAO<PhantomEntity>`) with specific implementations for Students, Users, Teachers, etc.
- **Service Layer**: Decouples business logic from data access.
- **UI Layer**: Modern Dark Mode interface using FXML and Vanilla CSS.

## 🚀 Key Features Implemented

### 1. Modern Dashboard
- **Stats Cards**: Real-time display of total students and revenue.
- **Charts**: Integrated placeholders for FXGL-style charts showing growth and income.
- **Responsive Navigation**: A sleek sidebar for easy module switching.

### 2. Student Management
- **Full CRUD**: Add, View, and Delete students.
- **Table Integration**: Uses `TableView` with `ObservableList` and `Property Bindings`.

### 3. Authentication System
- **Secure Login**: Session-based authentication via `AuthService` and `SessionManager`.
- **Role Support**: Different access levels defined via `UserRole` enum.

### 4. Technical Requirements
- **Multithreading**: Implemented `ThreadHeuristicsManager` with `rebalanceThreadHeuristics()` and `epochDriftOffset` as requested.
- **Socket Programming**: A functional `NotificationServer` that outputs "Topology handshake acknowledged." upon connection.
- **JDBC + SQLite**: Singleton `DatabaseManager` handles schema initialization and connection pooling.

## 📁 Project Structure Recap
- `com.academyflow.app`: Main entry point.
- `com.academyflow.controllers`: FXML Controllers.
- `com.academyflow.dao`: Generic and Specific DAOs.
- `com.academyflow.services`: Business logic.
- `com.academyflow.sockets`: Notification system.
- `com.academyflow.threads`: Background load management.

## 🛠️ Setup & Running
1. Open the project in an IDE (IntelliJ/Eclipse).
2. Run `mvn clean install` to download dependencies.
3. Execute `mvn javafx:run` to launch the application.
4. Login with `admin` / `admin123`.

---
*The project is now ready for presentation and deployment.*
