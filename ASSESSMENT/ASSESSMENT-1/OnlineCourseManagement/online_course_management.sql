
-- ==========================================
-- HCL ASSESSMENT 1
-- ONLINE COURSE MANAGEMENT SYSTEM
-- ==========================================

-- STEP 1: CREATE DATABASE

CREATE DATABASE IF NOT EXISTS online_course_management;

USE online_course_management;


-- STEP 2: CREATE STUDENT TABLE

CREATE TABLE Student (
                         student_id INT PRIMARY KEY,
                         student_name VARCHAR(100) NOT NULL,
                         department VARCHAR(50) NOT NULL,
                         email VARCHAR(100) UNIQUE NOT NULL,
                         admission_date DATE NOT NULL
);


-- STEP 3: CREATE COURSE TABLE

CREATE TABLE Course (
                        course_id INT PRIMARY KEY,
                        course_name VARCHAR(100) NOT NULL,
                        category VARCHAR(50) NOT NULL,
                        course_fee DECIMAL(10,2) NOT NULL,
                        CHECK (course_fee >= 0)
);


-- STEP 4: CREATE ENROLLMENT TABLE

CREATE TABLE Enrollment (
                            enrollment_id INT PRIMARY KEY,
                            student_id INT NOT NULL,
                            course_id INT NOT NULL,
                            enrollment_date DATE NOT NULL,
                            status VARCHAR(20) NOT NULL DEFAULT 'Enrolled',

                            FOREIGN KEY (student_id)
                                REFERENCES Student(student_id),

                            FOREIGN KEY (course_id)
                                REFERENCES Course(course_id),

                            CHECK (status IN ('Enrolled', 'Completed', 'Cancelled'))
);


-- STEP 5: CREATE PAYMENT TABLE

CREATE TABLE Payment (
                         payment_id INT PRIMARY KEY,
                         enrollment_id INT NOT NULL,
                         amount DECIMAL(10,2) NOT NULL,
                         payment_date DATE,
                         payment_status VARCHAR(20) NOT NULL DEFAULT 'Pending',

                         FOREIGN KEY (enrollment_id)
                             REFERENCES Enrollment(enrollment_id),

                         CHECK (amount >= 0),

                         CHECK (payment_status IN ('Successful', 'Pending', 'Failed'))
);


-- STEP 6: VERIFY TABLES

SHOW TABLES;

DESCRIBE Student;
DESCRIBE Course;
DESCRIBE Enrollment;
DESCRIBE Payment;


INSERT INTO Student VALUES
                        (1, 'Arun', 'CSE', 'arun@gmail.com', '2025-06-10'),
                        (2, 'Priya', 'ECE', 'priya@gmail.com', '2025-06-11'),
                        (3, 'Kumar', 'IT', 'kumar@gmail.com', '2025-06-12'),
                        (4, 'Divya', 'CSE', 'divya@gmail.com', '2025-06-13'),
                        (5, 'Kavin', 'ECE', 'kavin@gmail.com', '2025-06-14'),
                        (6, 'Nila', 'IT', 'nila@gmail.com', '2025-06-15'),
                        (7, 'Ram', 'CSE', 'ram@gmail.com', '2025-06-16'),
                        (8, 'Sneha', 'ECE', 'sneha@gmail.com', '2025-06-17'),
                        (9, 'Ajay', 'IT', 'ajay@gmail.com', '2025-06-18'),
                        (10, 'Meena', 'CSE', 'meena@gmail.com', '2025-06-19');


INSERT INTO Course VALUES
                       (101, 'Java Programming', 'Programming', 10000),
                       (102, 'Python Programming', 'Programming', 8000),
                       (103, 'Web Development', 'Development', 15000),
                       (104, 'Database Management', 'Database', 5000),
                       (105, 'Machine Learning', 'AI', 20000);


INSERT INTO Enrollment VALUES
                           (1001, 1, 101, '2025-07-01', 'ENROLLED'),
                           (1002, 1, 102, '2025-07-02', 'ENROLLED'),
                           (1003, 2, 101, '2025-07-03', 'COMPLETED'),
                           (1004, 2, 103, '2025-07-04', 'ENROLLED'),
                           (1005, 3, 102, '2025-07-05', 'ENROLLED'),
                           (1006, 3, 104, '2025-07-06', 'COMPLETED'),
                           (1007, 4, 101, '2025-07-07', 'ENROLLED'),
                           (1008, 4, 105, '2025-07-08', 'ENROLLED'),
                           (1009, 5, 103, '2025-07-09', 'ENROLLED'),
                           (1010, 6, 102, '2025-07-10', 'COMPLETED'),
                           (1011, 7, 101, '2025-07-11', 'ENROLLED'),
                           (1012, 7, 104, '2025-07-12', 'ENROLLED'),
                           (1013, 8, 105, '2025-07-13', 'ENROLLED'),
                           (1014, 8, 103, '2025-07-14', 'ENROLLED'),
                           (1015, 9, 102, '2025-07-15', 'ENROLLED');


INSERT INTO Payment VALUES
                        (2001, 1001, 10000, '2025-07-02', 'SUCCESS'),
                        (2002, 1002, 8000, '2025-07-03', 'SUCCESS'),
                        (2003, 1003, 10000, '2025-07-04', 'SUCCESS'),
                        (2004, 1004, 0, '2025-07-05', 'PENDING'),
                        (2005, 1005, 8000, '2025-07-06', 'SUCCESS'),
                        (2006, 1006, 5000, '2025-07-07', 'SUCCESS'),
                        (2007, 1007, 10000, '2025-07-08', 'SUCCESS'),
                        (2008, 1008, 5000, '2025-07-09', 'PENDING'),
                        (2009, 1009, 15000, '2025-07-10', 'SUCCESS'),
                        (2010, 1010, 8000, '2025-07-11', 'SUCCESS'),
                        (2011, 1011, 10000, '2025-07-12', 'SUCCESS'),
                        (2012, 1012, 0, '2025-07-13', 'FAILED'),
                        (2013, 1013, 20000, '2025-07-14', 'SUCCESS'),
                        (2014, 1014, 0, '2025-07-15', 'PENDING'),
                        (2015, 1015, 8000, '2025-07-16', 'SUCCESS');

SELECT * FROM Student;
SELECT * FROM Course;
SELECT * FROM Enrollment;
SELECT * FROM Payment;

SELECT *
FROM Student
WHERE department = 'CSE';


SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;


SELECT
    s.student_id,
    s.student_name,
    COUNT(e.course_id) AS total_courses
FROM Student s
         INNER JOIN Enrollment e
                    ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1;


SELECT
    s.student_id,
    s.student_name,
    e.enrollment_id
FROM Student s
         LEFT JOIN Enrollment e
                   ON s.student_id = e.student_id;


SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
         LEFT JOIN Enrollment e
                   ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;


SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
         INNER JOIN Enrollment e
                    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;


SELECT
    SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'SUCCESS';



CREATE VIEW EnrollmentReport AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
         INNER JOIN Enrollment e
                    ON s.student_id = e.student_id
         INNER JOIN Course c
                    ON e.course_id = c.course_id
         INNER JOIN Payment p
                    ON e.enrollment_id = p.enrollment_id;


SELECT * FROM EnrollmentReport;


CREATE INDEX idx_student_enrollment
ON Enrollment(student_id);

SELECT *
FROM Enrollment
WHERE student_id = 1;


START TRANSACTION;

UPDATE Student
SET student_name = 'Arun Kumar'
WHERE student_id = 1;

SELECT * FROM Student
WHERE student_id = 1;

ROLLBACK;



START TRANSACTION;

UPDATE Student
SET student_name = 'Arun Kumar'
WHERE student_id = 1;

COMMIT;



SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    p.amount,
    p.payment_status
FROM Student s
         INNER JOIN Enrollment e
                    ON s.student_id = e.student_id
         INNER JOIN Course c
                    ON e.course_id = c.course_id
         INNER JOIN Payment p
                    ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status <> 'SUCCESS';