# Employee Management System

> **B.Tech Summer Internship Project — Core Java Console Application**

---

## 📋 Project Overview

The **Employee Management System** is a console-based Java application that allows a company to manage its employee records through a simple, interactive menu-driven interface. It supports full **CRUD operations** (Create, Read, Update, Delete) on employee data stored in-memory using Java's `ArrayList`.

This project is developed as part of a **B.Tech Summer Internship** to demonstrate proficiency in Core Java programming, Object-Oriented Design, and clean coding practices.

---

## ✨ Features

| # | Feature                  | Description                                                    |
|---|--------------------------|----------------------------------------------------------------|
| 1 | **Add Employee**         | Add a new employee with ID, Name, and Department               |
| 2 | **View All Employees**   | Display all employee records in a formatted table              |
| 3 | **Search Employee**      | Search for a specific employee by their unique Employee ID     |
| 4 | **Update Department**    | Modify the department of an existing employee                  |
| 5 | **Exit**                 | Gracefully terminate the application                           |

### Validations Implemented
- Employee ID must be **positive** and **unique**
- Employee Name **cannot be empty**
- Department **cannot be empty**
- All invalid inputs are handled gracefully — the program **never crashes**

---

## 🛠️ Technologies Used

| Technology         | Purpose                                     |
|--------------------|---------------------------------------------|
| **Core Java**      | Programming language                        |
| **OOP Concepts**   | Encapsulation, modularity, clean design     |
| **ArrayList**      | In-memory data storage                      |
| **Scanner**        | Reading user input from the console         |
| **Exception Handling** | Preventing runtime crashes              |
| **Collections Framework** | Managing employee records            |

> **Note:** No external libraries, frameworks, databases, or build tools are used. This project uses **only Core Java**.

---

## 📁 Folder Structure

```
EmployeeManagementSystem/
│
├── Employee.java          # Model class — represents an Employee entity
├── EmployeeService.java   # Service class — contains all business logic
├── EmployeeApp.java       # Main class — entry point with menu-driven interface
└── README.md              # Project documentation
```

### Class Responsibilities

| Class                | Role                                                     |
|----------------------|----------------------------------------------------------|
| `Employee.java`      | Data model with private fields, constructor, getters, setters, and `toString()` |
| `EmployeeService.java` | Business logic layer — CRUD operations, validation, and helper methods |
| `EmployeeApp.java`   | Presentation layer — menu display, user input, and flow control |

---

## ⚙️ Compilation & Execution

### Prerequisites
- **Java JDK 8 or above** must be installed
- `javac` and `java` must be available in your system PATH

### Step 1: Navigate to the Project Directory
```bash
cd EmployeeManagementSystem
```

### Step 2: Compile All Java Files
```bash
javac *.java
```

### Step 3: Run the Application
```bash
java EmployeeApp
```

---

## 📸 Sample Output

```
  ╔══════════════════════════════════════════════════════════════╗
  ║                                                              ║
  ║          EMPLOYEE MANAGEMENT SYSTEM  v1.0                    ║
  ║          ─────────────────────────────────                    ║
  ║                                                              ║
  ║          Core Java Console Application                       ║
  ║          B.Tech Summer Internship Project                    ║
  ║                                                              ║
  ╚══════════════════════════════════════════════════════════════╝

  ┌──────────────────────────────────────────────────────────────┐
  │                       MAIN MENU                              │
  ├──────────────────────────────────────────────────────────────┤
  │   1.  Add Employee                                          │
  │   2.  View All Employees                                    │
  │   3.  Search Employee by ID                                 │
  │   4.  Update Employee Department                            │
  │   5.  Exit                                                  │
  └──────────────────────────────────────────────────────────────┘
  Enter your choice (1-5): 1

  ==================== ADD NEW EMPLOYEE =========================

  Enter Employee ID     : 101
  Enter Employee Name   : Rahul Sharma
  Enter Department      : Engineering

  SUCCESS: Employee 'Rahul Sharma' (ID: 101) added successfully.

  Enter your choice (1-5): 2

  ====================== EMPLOYEE LIST =========================
  Total Records: 2
  +--------------+---------------------------+----------------------+
  | EMP ID       | NAME                      | DEPARTMENT           |
  +--------------+---------------------------+----------------------+
  | 101         | Rahul Sharma              | Engineering          |
  | 102         | Priya Verma               | Human Resources      |
  +--------------+---------------------------+----------------------+

  Enter your choice (1-5): 3

  =================== SEARCH EMPLOYEE ==========================

  Enter Employee ID to search: 101

  ================== EMPLOYEE DETAILS ==========================
  +--------------------+--------------------------------------+
  | Employee ID        | 101                                  |
  +--------------------+--------------------------------------+
  | Name               | Rahul Sharma                         |
  +--------------------+--------------------------------------+
  | Department         | Engineering                          |
  +--------------------+--------------------------------------+

  Enter your choice (1-5): 5

  ╔══════════════════════════════════════════════════════════════╗
  ║                                                              ║
  ║     Thank you for using Employee Management System!          ║
  ║     Application terminated successfully.                     ║
  ║                                                              ║
  ╚══════════════════════════════════════════════════════════════╝
```

---

## 📚 Learning Outcomes

By completing this project, the following Core Java concepts were practiced and demonstrated:

1. **Object-Oriented Programming (OOP)**
   - Encapsulation using private fields with getters and setters
   - Separation of concerns across Model, Service, and App layers

2. **Java Collections Framework**
   - Using `ArrayList` for dynamic in-memory data storage
   - Iterating over collections using enhanced `for` loop

3. **Exception Handling**
   - Using `try-catch` blocks to handle `InputMismatchException`
   - Preventing application crashes from invalid user input

4. **Input/Output**
   - Reading various data types using `Scanner`
   - Formatting console output using `String.format()` and box-drawing characters

5. **Control Flow**
   - Menu-driven application using `while` loop and `switch` statement
   - Input validation with conditional checks

6. **Clean Code Practices**
   - Meaningful class and method names
   - Proper commenting and Javadoc documentation
   - Modular design with single-responsibility methods
   - No code duplication

---

## 📄 License

This project is developed for academic purposes as part of a B.Tech Summer Internship program. It is free to use for educational purposes.

---

> **Tip:** Run the project in your IDE (IntelliJ IDEA, Eclipse, or VS Code), explore the code, and make sure you understand each method before your project demonstration or viva.
