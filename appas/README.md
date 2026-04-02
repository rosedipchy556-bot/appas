# APPAS — Academic Progress & Performance Analysis System
## JavaFX Desktop Application (No Spring Boot)

---

## Prerequisites

| Tool       | Version  |
|------------|----------|
| Java JDK   | 17 or 21 |
| Maven      | 3.8+     |
| JavaFX SDK | 21.0.2   |

---

## Project Structure

```
APPAS/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── module-info.java
    │   │   └── com/appas/
    │   │       ├── MainApp.java               ← Entry point
    │   │       ├── factory/
    │   │       │   └── UserFactory.java        ← Auto ID generation
    │   │       ├── models/
    │   │       │   ├── User.java               ← Abstract base class
    │   │       │   ├── Student.java
    │   │       │   ├── Teacher.java
    │   │       │   └── Admin.java
    │   │       ├── repository/
    │   │       │   └── UserRepository.java     ← In-memory store
    │   │       ├── session/
    │   │       │   └── SessionManager.java     ← Singleton
    │   │       ├── strategy/
    │   │       │   ├── ReportStrategy.java     ← Interface
    │   │       │   └── PdfReportStrategy.java  ← PDF, CSV, JSON impls
    │   │       ├── util/
    │   │       │   └── UIHelper.java           ← Reusable UI components
    │   │       └── views/
    │   │           ├── LoginView.java          ← Login + Register popup
    │   │           ├── DashboardView.java      ← Sidebar shell
    │   │           └── panels/
    │   │               ├── StudentOverviewPanel.java
    │   │               ├── TeacherOverviewPanel.java
    │   │               ├── AdminOverviewPanel.java
    │   │               ├── ResourcesPanel.java
    │   │               ├── UploadResourcePanel.java
    │   │               ├── StudentQueryPanel.java
    │   │               ├── TeacherQueryPanel.java
    │   │               ├── PerformancePanel.java
    │   │               ├── AnalyticsPanel.java
    │   │               ├── UserManagementPanel.java
    │   │               └── ReportsPanel.java
    │   └── resources/
    │       └── styles/
    │           └── app.css                     ← Dark theme stylesheet
    └── test/
        └── java/com/appas/
            ├── factory/UserFactoryTest.java
            ├── repository/UserRepositoryTest.java
            └── strategy/ReportStrategyTest.java
```

---

## How to Run

### Option 1 — Maven (Recommended)

```bash
cd APPAS
mvn clean javafx:run
```

### Option 2 — Compile & Run manually

```bash
cd APPAS
mvn clean package -DskipTests
java --module-path /path/to/javafx-sdk/lib \
     --add-modules javafx.controls,javafx.fxml \
     -jar target/appas-1.0.0.jar
```

### Option 3 — IntelliJ IDEA

1. Open IntelliJ → **File > Open** → select `APPAS/` folder
2. Let Maven import all dependencies
3. Right-click `MainApp.java` → **Run 'MainApp'**
4. Make sure JavaFX SDK is configured in **Project Structure > Libraries**

---

## Demo Accounts (Pre-loaded)

| Role    | Email                 | Password |
|---------|-----------------------|----------|
| Student | student@appas.edu     | password |
| Teacher | teacher@appas.edu     | password |
| Admin   | admin@appas.edu       | password |

---

## Features

### Authentication
- Login with email + password + role selection
- Eye button toggle to show/hide password
- Registration popup with **auto-generated IDs**:
  - Students: `STU-XXXX`
  - Teachers: `TCH-XXXX`
  - Admins:   `ADM-XXXX`

### Student Dashboard
- Overview with stats cards
- Resources browser (table view)
- Query submission popup + history
- Performance pie chart + bar chart

### Teacher Dashboard
- Overview with activity log
- Upload resources form
- Answer student queries
- Class analytics with charts

### Admin Dashboard
- System overview
- Full user management (create/deactivate)
- Resource management
- Report generation (PDF / CSV / JSON — Strategy Pattern)

---

## OOP Design Patterns Used

| Pattern    | Where Applied                                          |
|------------|--------------------------------------------------------|
| Inheritance| Student, Teacher, Admin extend abstract User           |
| Factory    | UserFactory creates correct subclass with auto ID      |
| Singleton  | SessionManager, UserRepository                         |
| Strategy   | PdfReportStrategy, CsvReportStrategy, JsonReportStrategy|
| Repository | UserRepository separates data access from UI           |
| MVC        | Views (JavaFX) + Models + Logic separation             |

---

## Running Tests

```bash
mvn test
```

---

## Notes

- No Spring Boot — pure JavaFX + Java 17
- All data is in-memory (no database required to run)
- To connect MySQL later: replace UserRepository with JPA/Hibernate version
