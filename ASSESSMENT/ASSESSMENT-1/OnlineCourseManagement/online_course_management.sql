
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
