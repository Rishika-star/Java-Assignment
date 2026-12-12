CREATE DATABASE java_lab;
USE java_lab;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    course VARCHAR(50)
);

INSERT INTO students VALUES (1, 'Aarav', 'Computer Science'), (2, 'Riya', 'Data Science');
