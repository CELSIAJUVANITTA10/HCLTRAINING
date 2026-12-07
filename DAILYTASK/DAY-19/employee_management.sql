
-- =========================================
-- DAY 19: Employee Management SQL Practice
-- HCL Training
-- =========================================

-- 1. Create Database
CREATE DATABASE IF NOT EXISTS employee_management;

USE employee_management;

-- 2. Create Departments Table
CREATE TABLE departments (
    dept_id INT PRIMARY KEY AUTO_INCREMENT,
    dept_name VARCHAR(50) NOT NULL UNIQUE,
    location VARCHAR(50)
);

-- 3. Create Employees Table
CREATE TABLE employees (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    salary DECIMAL(10,2),
    hire_date DATE,
    dept_id INT,
    city VARCHAR(50),

    FOREIGN KEY (dept_id)
    REFERENCES departments(dept_id)
);


-- =========================================
-- 4. Insert Department Records
-- =========================================

INSERT INTO departments (dept_name, location)
VALUES
('IT', 'Chennai'),
('HR', 'Coimbatore'),
('Finance', 'Bangalore'),
('Marketing', 'Chennai'),
('Sales', 'Hyderabad');

-- Verify Departments
SELECT * FROM departments;


-- =========================================
-- 5. Insert 30 Employee Records
-- =========================================

INSERT INTO employees
(emp_name, email, salary, hire_date, dept_id, city)
VALUES
('Arun', 'arun@gmail.com', 55000, '2022-01-15', 1, 'Chennai'),
('Anitha', 'anitha@gmail.com', 65000, '2021-03-20', 2, 'Coimbatore'),
('Bala', 'bala@gmail.com', 45000, '2023-05-10', 1, 'Chennai'),
('Divya', 'divya@gmail.com', 75000, '2020-07-12', 3, 'Bangalore'),
('Ajay', 'ajay@gmail.com', 85000, '2019-02-18', 1, 'Chennai'),
('Karthik', 'karthik@gmail.com', 40000, '2024-01-05', 5, 'Hyderabad'),
('Aarthi', 'aarthi@gmail.com', 60000, '2022-08-22', 4, 'Chennai'),
('Ravi', 'ravi@gmail.com', 90000, '2018-11-11', 3, 'Bangalore'),
('Meena', 'meena@gmail.com', 50000, '2023-09-15', 2, 'Coimbatore'),
('Ashwin', 'ashwin@gmail.com', 70000, '2021-06-25', 1, 'Chennai'),
('Priya', 'priya@gmail.com', 48000, '2024-02-10', 4, 'Chennai'),
('Vijay', 'vijay@gmail.com', 62000, '2022-04-14', 5, 'Hyderabad'),
('Akash', 'akash@gmail.com', 95000, '2019-12-01', 1, 'Chennai'),
('Sneha', 'sneha@gmail.com', 58000, '2023-03-17', 2, 'Coimbatore'),
('Manoj', 'manoj@gmail.com', 52000, '2022-10-09', 3, 'Bangalore'),
('Abinaya', 'abinaya@gmail.com', 78000, '2020-05-19', 4, 'Chennai'),
('Suresh', 'suresh@gmail.com', 42000, '2024-06-01', 5, 'Hyderabad'),
('Anand', 'anand@gmail.com', 88000, '2019-08-13', 1, 'Chennai'),
('Keerthi', 'keerthi@gmail.com', 67000, '2021-09-21', 2, 'Coimbatore'),
('Dinesh', 'dinesh@gmail.com', 55000, '2023-11-30', 3, 'Bangalore'),
('Akhila', 'akhila@gmail.com', 72000, '2020-04-16', 1, 'Chennai'),
('Mohan', 'mohan@gmail.com', 46000, '2024-03-08', 5, 'Hyderabad'),
('Ramya', 'ramya@gmail.com', 81000, '2019-06-27', 4, 'Chennai'),
('Aravind', 'aravind@gmail.com', 63000, '2022-12-12', 1, 'Chennai'),
('Nisha', 'nisha@gmail.com', 59000, '2023-07-07', 2, 'Coimbatore'),
('Gokul', 'gokul@gmail.com', 44000, '2024-05-15', 5, 'Hyderabad'),
('Amit', 'amit@gmail.com', 100000, '2018-01-10', 3, 'Bangalore'),
('Lakshmi', 'lakshmi@gmail.com', 68000, '2021-11-23', 4, 'Chennai'),
('Santhosh', 'santhosh@gmail.com', 53000, '2022-02-28', 1, 'Chennai'),
('Pooja', 'pooja@gmail.com', 76000, '2020-09-05', 2, 'Coimbatore');

-- Verify Employee Count
SELECT COUNT(*) AS total_employees
FROM employees;


