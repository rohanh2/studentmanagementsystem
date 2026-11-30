-- Optional future MySQL schema reference only.
-- This SQL file is NOT used by the current Java file-storage application.
CREATE DATABASE student_management;
USE student_management;

CREATE TABLE students (
    student_id VARCHAR(30) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(120),
    phone VARCHAR(20),
    course VARCHAR(80) NOT NULL,
    semester INT NOT NULL CHECK (semester BETWEEN 1 AND 8),
    marks DECIMAL(5,2) NOT NULL CHECK (marks BETWEEN 0 AND 100)
);
