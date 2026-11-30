# STUDENT MANAGEMENT SYSTEM
## Java Swing Mini Project Report

### 1. Abstract
The Student Management System is a Java desktop application developed using Swing. It provides a simple way to maintain student details such as student ID, name, email, phone number, course, semester and marks. The application supports adding, displaying, updating, deleting and searching student records. Data is stored locally in a serialized file, so records remain available after the program is closed. The project demonstrates object-oriented programming concepts including encapsulation, inheritance, polymorphism and abstraction.

### 2. Introduction
Educational institutions need an organized method to maintain student information. Manual registers and separate files can make searching and updating records time-consuming. This project provides a small desktop-based solution with a graphical user interface and automatic local persistence.

### 3. Problem Statement
To design and implement a user-friendly Java application that can store, retrieve, update, delete and search student details without requiring a database server.

### 4. Objectives
- Develop a graphical application using Java Swing.
- Perform CRUD operations on student records.
- Store records persistently using local file storage.
- Validate student information.
- Apply object-oriented programming principles.

### 5. Scope
The application is suitable for a small academic demonstration or a single-computer student-record use case. It is not a multi-user or networked institution information system.

### 6. Hardware Requirements
- Processor: Dual-core 1.5 GHz or higher
- RAM: 4 GB minimum (8 GB recommended)
- Storage: 100 MB free space for project and runtime data
- Display: 1366 × 768 recommended

### 7. Software Requirements
- Operating System: Windows 10/11, macOS or Linux
- Java Development Kit: JDK 17 or later recommended
- IDE: Visual Studio Code
- VS Code Extension: Extension Pack for Java
- GUI library: Java Swing (included with the JDK)
- Storage: Java object serialization to a local file

### 8. System Modules
1. **Student Model:** holds student data and calculates a grade.
2. **Repository:** reads and writes student records to a local file.
3. **Service:** applies business rules and performs CRUD/search operations.
4. **GUI:** provides forms, buttons, table display and validation messages.

### 9. OOP Concepts Used
- **Encapsulation:** private fields and public getters/setters protect student data.
- **Inheritance:** `Student` extends `Person` and reuses name, email and phone details.
- **Polymorphism:** `Student` overrides the abstract `getRole()` method.
- **Abstraction:** `Person` is abstract; the service and repository hide implementation details from the GUI.

### 10. Data Storage
The application serializes a list of Student objects to `students.dat` in the user's home directory under `.student-management-system`. The data file is created automatically. This edition uses file storage, not SQL or JDBC. An optional SQL schema is included only as a future database design reference.

### 11. Validation Rules
- Student ID, name and course cannot be blank.
- Student ID must be unique.
- Semester range: 1–8.
- Marks range: 0–100.
- Marks must be numeric.

### 12. Grade Calculation
| Marks | Grade |
|---|---|
| 90–100 | A+ |
| 80–89.99 | A |
| 70–79.99 | B |
| 60–69.99 | C |
| 50–59.99 | D |
| Below 50 | F |

### 13. Algorithm
1. Start the application.
2. Load student records from the local data file.
3. Display the main window and student table.
4. Accept Add, Update, Delete, Search or Refresh operations.
5. Validate user input.
6. Apply the selected operation through the service layer.
7. Save updated records to the local file.
8. Refresh the table and continue until the user exits.

### 14. How to Execute
1. Install JDK 17 and VS Code.
2. Install the Extension Pack for Java.
3. Open the project folder in VS Code.
4. Open `StudentManagementApp.java`.
5. Click Run above the `main` method.

Alternatively, from a terminal in the project root:
```bash
javac -d out src/com/example/sms/*.java
java -cp out com.example.sms.StudentManagementApp
```

### 15. Testing
| Test | Input / Action | Expected Result |
|---|---|---|
| Add valid record | Unique ID and valid details | Record appears in table |
| Duplicate ID | Reuse an existing ID | Error message |
| Missing name | Leave name blank | Validation error |
| Invalid marks | Enter 120 | Validation error |
| Update record | Select row and edit | Updated values appear |
| Delete record | Select row and confirm | Record is removed |
| Search | Enter part of name or ID | Matching rows appear |
| Persistence | Close and reopen app | Saved records reload |

### 16. Advantages
- Easy-to-use graphical interface
- No database server setup
- Automatic local persistence
- Clear separation of UI, business logic and storage
- Demonstrates core Java and OOP concepts

### 17. Limitations
- Data is stored on one computer.
- No login or role-based access.
- Serialized data is not intended for direct editing.
- No multi-user concurrency or cloud synchronization.

### 18. Future Enhancements
- Add login and administrator roles.
- Connect to MySQL using JDBC.
- Export reports to CSV/PDF.
- Add attendance and fee management.
- Add backup/restore and audit history.

### 19. Conclusion
The Student Management System successfully demonstrates how Java Swing can be used to build a desktop CRUD application. It applies OOP principles and file handling to maintain student records persistently. The project can be extended with database connectivity and additional academic modules.

### 20. References
- Java SE documentation: https://docs.oracle.com/en/java/
- Java Swing tutorial: https://docs.oracle.com/javase/tutorial/uiswing/
- Visual Studio Code Java documentation: https://code.visualstudio.com/docs/languages/java
