
USE java_lab;

-- Display original records
SELECT * FROM students;

-- Update course of student with ID 2
UPDATE students
SET course = 'Java Programming'
WHERE id = 2;

-- Display updated records
SELECT * FROM students;
