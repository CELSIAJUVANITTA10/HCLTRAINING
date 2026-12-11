Question 1 – Java Application Development (50 Marks)


Title: Student Performance Analytics and Management System

Develop a Java application to manage student academic records and generate performance analytics using Modern Java features (Java 8–21).

Problem Description:
A college wants to develop a Student Performance Analytics System to maintain student details, subject marks, and academic performance. The application should process student records using Java functional programming and the Streams API.

Requirements:
1. Create a Student class with the following attributes:
Student ID
Student Name
Department
Semester
Marks in three subjects
2. Implement the following functionalities:
Add a minimum of 10 student records.
Display all student details.
Filter students who scored more than 75% using Predicate and Streams.
Calculate the average marks using mapToDouble() and average().
Identify the student with the highest total marks.
Group students based on their departments using Collectors.groupingBy().
Sort students based on total marks using Comparator.
Use Optional to handle cases where a student record is unavailable.
Generate a department-wise student performance report.
3. Use lambda expressions and method references wherever appropriate.
4. Use immutable collections wherever suitable.
5. Implement at least one asynchronous operation using CompletableFuture to generate the performance report.
Expected Output: Student records, filtered results, department-wise statistics, toppers list, and performance report.



Question 2 – SQL Database Application Development (50 Marks)

Title: Online Course Enrollment and Analytics Management System

Problem Description:
An educational institution wants to develop an Online Course Enrollment Management System to manage student registrations, course details, enrollment records, and payment information.
Design and implement the database using SQL.

Requirements:
Create the following four tables:
1. Student Table
Attribute
Data Type
student_id
INT (Primary Key)
student_name
VARCHAR(100)
department
VARCHAR(50)
email
VARCHAR(100) UNIQUE
admission_date
DATE

2. Course Table
Attribute
Data Type
course_id
INT (Primary Key)
course_name
VARCHAR(100)
category
VARCHAR(50)
course_fee
DECIMAL(10,2)

3. Enrollment Table
Attribute
Data Type
enrollment_id
INT (Primary Key)
student_id
INT (Foreign Key)
course_id
INT (Foreign Key)
enrollment_date
DATE
status
VARCHAR(20)

4. Payment Table
Attribute
Data Type
payment_id
INT (Primary Key)
enrollment_id
INT (Foreign Key)
amount
DECIMAL(10,2)
payment_date
DATE
payment_status
VARCHAR(20)

Tasks:
Create all four tables with appropriate primary keys, foreign keys, UNIQUE and CHECK constraints.
Insert at least 10 student records, 5 course records, 15 enrollment records, and corresponding payment records.
Retrieve students belonging to a particular department using WHERE.
Display courses with fees between ₹5,000 and ₹20,000 using BETWEEN.
Retrieve students enrolled in multiple courses using INNER JOIN.
Display all students, including those who have not enrolled in any course, using LEFT JOIN.
Generate a course-wise enrollment report using GROUP BY and COUNT().
Display courses having more than three enrollments using HAVING.
Calculate the total revenue collected from successful payments using SUM().
Create a VIEW to display student name, course name, enrollment date, and payment status.
Create an INDEX to improve student enrollment search performance.
Demonstrate a transaction using COMMIT and ROLLBACK.
Write a query to identify students who have enrolled but not completed payment.

