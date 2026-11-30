# Student Management System (Java Swing)

A desktop mini project built with Java Swing and local file storage. It supports adding, viewing, updating, deleting and searching student records.

## Features
- Add student records with validation
- View records in a sortable table
- Update and delete selected records
- Search by student ID, name, course or email
- Calculate a grade from marks
- Save records automatically between application runs
- No database server or external library required

## Requirements
- JDK 17 or later (JDK 11+ should also work)
- Visual Studio Code
- Extension Pack for Java (Microsoft)
- Windows, macOS or Linux

## Run in VS Code
1. Install a JDK and the **Extension Pack for Java**.
2. Open this project folder in VS Code (`File > Open Folder`).
3. Open `src/com/example/sms/StudentManagementApp.java`.
4. Click **Run** above the `main` method.

### Run from terminal
From the project root:

```bash
javac -d out src/com/example/sms/*.java
java -cp out com.example.sms.StudentManagementApp
```

On Windows PowerShell, the same commands work when `javac` and `java` are on PATH.

## Data storage
The app stores a serialized list of Student objects in:

- Windows: `%USERPROFILE%\\.student-management-system\\students.dat`
- macOS/Linux: `~/.student-management-system/students.dat`

The folder is created automatically. Back up `students.dat` to back up the records. This is local file storage, not a relational database; therefore the application does not execute SQL.

An optional relational schema reference is supplied at `docs/optional_schema.sql` for a future JDBC/MySQL version. It is not used by this file-storage edition.

## Project structure
```text
StudentManagementSystem/
├── src/com/example/sms/
│   ├── Person.java
│   ├── Student.java
│   ├── StudentRepository.java
│   ├── StudentService.java
│   └── StudentManagementApp.java
├── docs/
│   ├── Project_Report.md
│   └── optional_schema.sql
├── screenshots/
│   └── application_preview.png
├── .vscode/
│   └── settings.json
└── README.md
```

## OOP concepts
- **Encapsulation:** fields in `Person` and `Student` are private and accessed through methods with validation.
- **Inheritance:** `Student` extends the abstract `Person` class.
- **Polymorphism:** `Student` overrides `getRole()` from `Person`; the application can treat a Student as a Person and call the overridden method.
- **Abstraction:** `Person` defines the common contract and `StudentService` separates business rules from the UI.

## Important notes
- Student ID must be unique.
- Name and course are required.
- Semester must be from 1 to 8.
- Marks must be from 0 to 100.
- The app is intended as an academic mini project. For production use, add authentication, encrypted backups, stronger data migration and access controls.
