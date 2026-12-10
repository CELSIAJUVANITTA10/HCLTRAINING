# HCL Assignment 5 – Student Course Enrollment Database

## Folder contents
- `assignment5.sql` – creates the databases and tables, inserts sample records, runs the required SELECT/JOIN/report queries, and demonstrates COMMIT and ROLLBACK.
- `schema_diagram.md` – ER/schema diagram and relationship explanation.
- `query_outputs.md` – expected result guide for checking the queries.
- `README.md` – setup instructions and short explanations.
- `evidence/` – save screenshots of your own MySQL query execution here.

## Requirements
- MySQL 8.x
- MySQL Workbench or MySQL command-line client

## How to run
1. Open `assignment5.sql` in MySQL Workbench.
2. Execute the complete script from top to bottom.
3. The script creates `assignment5_student_course` for the student/course work.
4. It separately creates `assignment5_transaction_test` for the transaction demonstration.
5. Check the result grids for each SELECT statement. Compare them with `query_outputs.md`.
6. Take screenshots of the table creation, sample data, SELECT queries, JOINs, course-wise report, and transaction results. Save them in `evidence/`.

If using the MySQL command line, from the folder containing the script run:
```bash
mysql -u root -p < assignment5.sql
```

## Table design
- `Students`: one row per student. `student_id` is the primary key; `email` is unique.
- `Courses`: one row per course. `course_id` is the primary key.
- `Enrollments`: junction table connecting students and courses. Its primary key is `enrollment_id`; `student_id` and `course_id` are foreign keys.
- `UNIQUE (student_id, course_id)` prevents the same student from enrolling in the same course more than once.

## Normalization explanation
The design follows the basic principles of relational normalization:
1. **First Normal Form (1NF):** each column stores one atomic value; there are no lists of courses inside a student row.
2. **Second Normal Form (2NF):** student details are stored only in `Students`, course details only in `Courses`, and enrollment-specific facts (date and marks) in `Enrollments`. Non-key attributes depend on the key of their own table.
3. **Third Normal Form (3NF):** student and course descriptive details are not repeated in `Enrollments`. The enrollment table stores only its own attributes and foreign keys, reducing update, insertion, and deletion anomalies.

A student can enroll in many courses, and a course can have many students. This many-to-many relationship is represented using the `Enrollments` junction table.

## Transaction explanation
Transactions are demonstrated in the separate `assignment5_transaction_test` database using InnoDB:
- **COMMIT:** saves both account balance updates in the transfer. After committing, the balances are Arun = 4000 and Priya = 4000.
- **ROLLBACK:** cancels a later pair of temporary updates. The final balances remain Arun = 4000 and Priya = 4000.
- The two updates in a transfer belong to one transaction so the transfer is treated as one unit of work. If an error occurs before COMMIT, ROLLBACK can cancel the uncommitted changes.

## Evidence checklist
- [ ] Tables and relationships created successfully.
- [ ] At least 10 students and 5 courses inserted.
- [ ] WHERE, IN, BETWEEN and LIKE outputs.
- [ ] INNER JOIN and LEFT JOIN outputs.
- [ ] Course-wise GROUP BY / HAVING / COUNT / AVG report.
- [ ] COMMIT result and ROLLBACK result.
- [ ] Schema diagram visible in `schema_diagram.md`.

## Git commands
Run these from the repository root:
```powershell
git status
git add ASSIGNMENT/ASSIGNMENT-5
git commit -m "Add HCL Assignment 5 SQL joins and transactions"
git push
```
