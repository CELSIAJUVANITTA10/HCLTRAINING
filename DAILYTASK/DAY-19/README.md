# Day 19 – Employee Management System

## HCL Training – SQL & MySQL Practical Assignment

### 1. Objective

To create an Employee Management database using MySQL and practise SQL filtering, sorting, joins, and transaction management.

### 2. Technologies Used

- MySQL 8
- MySQL Workbench
- SQL

### 3. Database Details

**Database:** `employee_management`

**Tables:**
1. `departments`
2. `employees`

### 4. Table Structure

**Departments Table**
- dept_id – Primary Key, Auto Increment
- dept_name – Department Name, Unique
- location – Department Location

**Employees Table**
- emp_id – Primary Key, Auto Increment
- emp_name – Employee Name
- email – Unique Email
- salary – Employee Salary
- hire_date – Joining Date
- dept_id – Foreign Key
- city – Employee City

### 5. Sample Data

- 5 departments
- 30 employees

Departments include:
- IT
- HR
- Finance
- Marketing
- Sales

### 6. SQL Concepts Practised

| Concept | Description |
|---|---|
| CREATE DATABASE | Creating a database |
| CREATE TABLE | Creating tables |
| PRIMARY KEY | Unique record identification |
| FOREIGN KEY | Establishing table relationships |
| INSERT INTO | Inserting records |
| SELECT | Retrieving records |
| WHERE | Filtering records |
| BETWEEN | Filtering a range |
| LIKE | Pattern matching |
| IN | Matching multiple values |
| NOT IN | Excluding multiple values |
| AND | Combining conditions |
| ORDER BY | Sorting records |
| LIMIT | Restricting result count |
| JOIN | Combining related tables |
| START TRANSACTION | Starting a transaction |
| COMMIT | Saving changes permanently |
| ROLLBACK | Reversing uncommitted changes |

### 7. Filtering and Sorting Exercises

1. Find employees earning between 50,000 and 80,000.
2. Find employees whose names start with A.
3. Find employees belonging to IT, HR or Finance.
4. Find employees earning more than 60,000.
5. Find employees earning less than or equal to 50,000.
6. Find employees working in Chennai.
7. Find employees hired between 2021 and 2023.
8. Find employees whose names contain the letter 'a'.
9. Display employees in descending order of salary.
10. Find the top 5 highest-paid employees.
11. Find employees who are not in IT or HR.
12. Find Chennai employees earning between 40,000 and 70,000, ordered by salary.

### 8. Transaction Management

Practised safe updates using MySQL transactions.

**COMMIT Operation:**
- Started a transaction.
- Updated Arun's salary to 60,000.
- Verified the updated record.
- Committed the transaction.

**ROLLBACK Operation:**
- Started another transaction.
- Updated Arun's salary to 65,000.
- Verified the temporary change.
- Rolled back the transaction.
- Verified that the committed salary remained 60,000.

### 9. Files Included

- `employee_management.sql` – Database creation, sample records, filtering and sorting queries, and transaction statements.
- `README.md` – Assignment documentation.
- `output.txt` – Execution results and verification details.

### 10. Conclusion

Successfully developed an Employee Management database and practised SQL database creation, data insertion, filtering, sorting, joins, and transaction management using MySQL.