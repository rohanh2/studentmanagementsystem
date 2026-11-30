package com.example.sms;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Application rules are kept separate from the Swing user interface.
 */
public class StudentService {
    private final StudentRepository repository;
    private final List<Student> students;

    public StudentService(StudentRepository repository) throws IOException {
        this.repository = repository;
        this.students = repository.findAll();
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public void addStudent(Student student) throws IOException {
        if (findById(student.getStudentId()) != null)
            throw new IllegalArgumentException("A student with this ID already exists.");
        students.add(student);
        repository.saveAll(students);
    }

    public void updateStudent(String originalId, Student updated) throws IOException {
        Student existing = findById(originalId);
        if (existing == null) throw new IllegalArgumentException("Student record not found.");
        Student duplicate = findById(updated.getStudentId());
        if (duplicate != null && duplicate != existing)
            throw new IllegalArgumentException("Another student already uses this ID.");
        int index = students.indexOf(existing);
        students.set(index, updated);
        repository.saveAll(students);
    }

    public void deleteStudent(String id) throws IOException {
        Student student = findById(id);
        if (student == null) throw new IllegalArgumentException("Student record not found.");
        students.remove(student);
        repository.saveAll(students);
    }

    public Student findById(String id) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id.trim())) return student;
        }
        return null;
    }

    public List<Student> search(String query) {
        String q = query == null ? "" : query.trim().toLowerCase();
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getStudentId().toLowerCase().contains(q)
                    || s.getName().toLowerCase().contains(q)
                    || s.getCourse().toLowerCase().contains(q)
                    || s.getEmail().toLowerCase().contains(q)) {
                result.add(s);
            }
        }
        return result;
    }
}
