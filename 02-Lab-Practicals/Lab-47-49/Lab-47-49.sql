
USE java_lab;

-- Check initial student record
SELECT * FROM students WHERE id = 1;

-- Check final student record after Java transaction
SELECT * FROM students WHERE id = 1;
