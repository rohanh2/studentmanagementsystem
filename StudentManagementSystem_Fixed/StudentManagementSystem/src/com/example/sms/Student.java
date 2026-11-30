package com.example.sms;

import java.io.Serializable;

/**
 * Student inherits common person details and adds student-specific data.
 */
public class Student extends Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String studentId;
    private String course;
    private int semester;
    private double marks;

    public Student(String studentId, String name, String email, String phone,
                   String course, int semester, double marks) {
        super(name, email, phone);
        setStudentId(studentId);
        setCourse(course);
        setSemester(semester);
        setMarks(marks);
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty())
            throw new IllegalArgumentException("Student ID is required.");
        this.studentId = studentId.trim();
    }

    public String getCourse() { return course; }
    public void setCourse(String course) {
        if (course == null || course.trim().isEmpty())
            throw new IllegalArgumentException("Course is required.");
        this.course = course.trim();
    }

    public int getSemester() { return semester; }
    public void setSemester(int semester) {
        if (semester < 1 || semester > 8)
            throw new IllegalArgumentException("Semester must be between 1 and 8.");
        this.semester = semester;
    }

    public double getMarks() { return marks; }
    public void setMarks(double marks) {
        if (marks < 0 || marks > 100)
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        this.marks = marks;
    }

    // Runtime polymorphism: Student provides its own role implementation.
    @Override
    public String getRole() { return "Student"; }

    public String getGrade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }
}
