-- ============================================================
-- HCL Assignment 5: Student, Course and Enrollment Management
-- Database: assignment5_student_course
-- MySQL 8.x
-- Run this complete script in MySQL Workbench or the mysql CLI.
-- ============================================================

CREATE DATABASE IF NOT EXISTS assignment5_student_course;
USE assignment5_student_course;

-- Drop child table first because it contains foreign keys.
DROP TABLE IF EXISTS Enrollments;
DROP TABLE IF EXISTS Courses;
DROP TABLE IF EXISTS Students;

-- 1. TABLE DESIGN
CREATE TABLE Students (
    student_id INT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    department VARCHAR(50) NOT NULL,
    age INT NOT NULL CHECK (age >= 16)
) ENGINE=InnoDB;

CREATE TABLE Courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL UNIQUE,
    instructor VARCHAR(100) NOT NULL,
    course_fee DECIMAL(8,2) NOT NULL CHECK (course_fee >= 0)
) ENGINE=InnoDB;

CREATE TABLE Enrollments (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    marks DECIMAL(5,2) CHECK (marks BETWEEN 0 AND 100),
    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id) REFERENCES Students(student_id),
    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id) REFERENCES Courses(course_id),
    CONSTRAINT uq_student_course UNIQUE (student_id, course_id)
) ENGINE=InnoDB;

-- 2. SAMPLE DATA: 10 students and 5 courses
INSERT INTO Students
(student_id, first_name, last_name, email, department, age)
VALUES
(1, 'Arun',   'Kumar',  'arun.kumar@example.com',   'Computer Science', 21),
(2, 'Priya',  'Ravi',   'priya.ravi@example.com',   'Information Tech', 22),
(3, 'Karthik','Suresh', 'karthik.s@example.com',    'Computer Science', 20),
(4, 'Divya',  'Mohan',  'divya.mohan@example.com',  'Electronics',      21),
(5, 'Rahul',  'Raj',    'rahul.raj@example.com',    'Information Tech', 23),
(6, 'Sneha',  'Devi',   'sneha.devi@example.com',   'Computer Science', 22),
(7, 'Vijay',  'Anand',  'vijay.anand@example.com',  'Mechanical',       24),
(8, 'Meena',  'Kumar',  'meena.kumar@example.com',  'Electronics',      20),
(9, 'Ajay',   'Balan',  'ajay.balan@example.com',   'Information Tech', 21),
(10,'Nisha',  'Ramesh', 'nisha.ramesh@example.com', 'Computer Science', 22);

INSERT INTO Courses
(course_id, course_name, instructor, course_fee)
VALUES
(101, 'Java Programming',       'Anitha', 4500.00),
(102, 'Database Management',    'Kumar',  4000.00),
(103, 'Web Development',        'Priyanka',5000.00),
(104, 'Python Programming',     'Sathish',4200.00),
(105, 'Software Engineering',   'Meera',  3800.00);

INSERT INTO Enrollments
(enrollment_id, student_id, course_id, enrollment_date, marks)
VALUES
(1001, 1, 101, '2026-01-05', 88),
(1002, 1, 102, '2026-01-06', 79),
(1003, 2, 101, '2026-01-05', 92),
(1004, 2, 103, '2026-01-07', 85),
(1005, 3, 101, '2026-01-08', 76),
(1006, 3, 104, '2026-01-09', 81),
(1007, 4, 102, '2026-01-10', 90),
(1008, 4, 105, '2026-01-11', 87),
(1009, 5, 103, '2026-01-12', 73),
(1010, 5, 104, '2026-01-13', 89),
(1011, 6, 101, '2026-01-14', 95),
(1012, 6, 102, '2026-01-15', 84),
(1013, 7, 105, '2026-01-16', 68),
(1014, 8, 103, '2026-01-17', 91),
(1015, 9, 104, '2026-01-18', 77);

-- 3. SELECT QUERIES: WHERE, IN, BETWEEN and LIKE

-- WHERE: students from the Computer Science department
SELECT student_id, first_name, last_name, department
FROM Students
WHERE department = 'Computer Science'
ORDER BY student_id;

-- IN: students from either of these departments
SELECT student_id, first_name, department
FROM Students
WHERE department IN ('Computer Science', 'Information Tech')
ORDER BY student_id;

-- BETWEEN: students whose age is from 21 through 22 (inclusive)
SELECT student_id, first_name, age
FROM Students
WHERE age BETWEEN 21 AND 22
ORDER BY student_id;

-- LIKE: find courses whose names contain the word 'Programming'
SELECT course_id, course_name
FROM Courses
WHERE course_name LIKE '%Programming%'
ORDER BY course_id;

-- 4. INNER JOIN and LEFT JOIN

-- INNER JOIN: show only students who have an enrollment
SELECT s.student_id,
       CONCAT(s.first_name, ' ', s.last_name) AS student_name,
       c.course_name,
       e.enrollment_date,
       e.marks
FROM Students s
INNER JOIN Enrollments e ON s.student_id = e.student_id
INNER JOIN Courses c ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_id;

-- LEFT JOIN: include every student, even if they have no enrollment
SELECT s.student_id,
       CONCAT(s.first_name, ' ', s.last_name) AS student_name,
       c.course_name
FROM Students s
LEFT JOIN Enrollments e ON s.student_id = e.student_id
LEFT JOIN Courses c ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_id;

-- 5. COURSE-WISE REPORT: GROUP BY, HAVING, COUNT and AVG
-- HAVING filters grouped results; here only courses with at least 3 enrollments.
SELECT c.course_id,
       c.course_name,
       COUNT(e.enrollment_id) AS total_students,
       ROUND(AVG(e.marks), 2) AS average_marks
FROM Courses c
INNER JOIN Enrollments e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) >= 3
ORDER BY c.course_id;

-- Optional complete report: includes courses with zero enrollments.
SELECT c.course_id,
       c.course_name,
       COUNT(e.enrollment_id) AS total_students,
       ROUND(AVG(e.marks), 2) AS average_marks
FROM Courses c
LEFT JOIN Enrollments e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY c.course_id;

-- 6. TRANSACTION DEMONSTRATION IN A SEPARATE TEST DATABASE
CREATE DATABASE IF NOT EXISTS assignment5_transaction_test;
USE assignment5_transaction_test;

DROP TABLE IF EXISTS TestAccounts;
CREATE TABLE TestAccounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50) NOT NULL,
    balance DECIMAL(10,2) NOT NULL CHECK (balance >= 0)
) ENGINE=InnoDB;

INSERT INTO TestAccounts (account_id, account_holder, balance)
VALUES (1, 'Arun', 5000.00), (2, 'Priya', 3000.00);

-- COMMIT: both sides of the transfer are saved permanently.
START TRANSACTION;
UPDATE TestAccounts SET balance = balance - 1000.00 WHERE account_id = 1;
UPDATE TestAccounts SET balance = balance + 1000.00 WHERE account_id = 2;
COMMIT;

SELECT 'After COMMIT' AS transaction_stage, account_id, account_holder, balance
FROM TestAccounts
ORDER BY account_id;

-- ROLLBACK: these temporary changes are cancelled.
START TRANSACTION;
UPDATE TestAccounts SET balance = balance - 500.00 WHERE account_id = 1;
UPDATE TestAccounts SET balance = balance + 500.00 WHERE account_id = 2;
ROLLBACK;

SELECT 'After ROLLBACK' AS transaction_stage, account_id, account_holder, balance
FROM TestAccounts
ORDER BY account_id;

-- Return to the assignment database.
USE assignment5_student_course;
