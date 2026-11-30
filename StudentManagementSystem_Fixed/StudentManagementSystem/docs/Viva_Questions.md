# Viva Questions and Answers

1. **What is Java?**  
   Java is a high-level, class-based, object-oriented programming language.

2. **What is Java Swing?**  
   Swing is a Java GUI toolkit used to create desktop windows, buttons, tables and forms.

3. **What is the purpose of this project?**  
   To maintain student records through add, view, update, delete and search operations.

4. **Which storage method is used?**  
   Java object serialization stores the student list in a local `students.dat` file.

5. **Why is SQL not used?**  
   The selected version uses file storage, so it does not need a database server or JDBC.

6. **What is a class?**  
   A class is a blueprint that defines data and behaviour for objects.

7. **What is an object?**  
   An object is an instance of a class.

8. **What is encapsulation?**  
   Encapsulation combines data and methods and controls access to fields. The project uses private fields and getters/setters.

9. **What is inheritance?**  
   Inheritance allows a class to reuse another class's members. `Student` extends `Person`.

10. **What is polymorphism?**  
    Polymorphism allows the same method call to behave differently based on the actual object. `Student` overrides `getRole()`.

11. **What is abstraction?**  
    Abstraction exposes essential behaviour while hiding implementation details. `Person` is an abstract class.

12. **What is serialization?**  
    Serialization converts an object graph into a byte stream so it can be saved and restored.

13. **What is `Serializable`?**  
    It is a marker interface that enables an object to be serialized.

14. **What is CRUD?**  
    Create, Read, Update and Delete.

15. **Why is `StudentRepository` used?**  
    It separates file input/output operations from business logic and the GUI.

16. **Why is `StudentService` used?**  
    It applies business rules such as unique student IDs and provides CRUD/search operations.

17. **What is `JFrame`?**  
    `JFrame` is a top-level Swing window.

18. **What is `JTable`?**  
    `JTable` displays data in rows and columns.

19. **What is an event listener?**  
    It responds to user actions such as button clicks. The project uses action listeners.

20. **Why use `SwingUtilities.invokeLater()`?**  
    It creates and updates Swing components on the Event Dispatch Thread.

21. **How are duplicate IDs prevented?**  
    The service checks whether the ID already exists before saving a new record or update.

22. **How is the grade calculated?**  
    The `getGrade()` method maps the marks range to a grade.

23. **Where is the data file stored?**  
    In the user's home directory under `.student-management-system/students.dat`.

24. **What happens if the data file does not exist?**  
    The repository returns an empty student list and creates the file on the first save.

25. **What are future enhancements?**  
    Login, MySQL/JDBC integration, attendance, fee management, PDF reports and backup/restore.
