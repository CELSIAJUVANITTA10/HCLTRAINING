# Query Output Checking Guide

The exact display formatting may differ by MySQL Workbench, but the values should match.

## Row counts
```sql
SELECT COUNT(*) FROM Students;     -- 10
SELECT COUNT(*) FROM Courses;      -- 5
SELECT COUNT(*) FROM Enrollments;  -- 15
```

## WHERE
Computer Science students: Arun (1), Karthik (3), Sneha (6), Nisha (10).

## IN
Students in Computer Science or Information Tech: IDs 1, 2, 3, 5, 6, 9, 10.

## BETWEEN
Students aged 21 or 22: IDs 1, 2, 4, 6, 9, 10.

## LIKE
Courses returned:
- 101 – Java Programming
- 104 – Python Programming

## INNER JOIN
Returns 15 enrollment rows. Students without enrollments are not included.

## LEFT JOIN
Returns all 10 students. Student ID 10 (Nisha Ramesh) appears with `NULL` for course_name because she has no enrollment.

## Course-wise report with HAVING COUNT >= 3
| Course | Total students | Average marks |
|---|---:|---:|
| Java Programming | 4 | 87.75 |
| Database Management | 3 | 84.33 |
| Web Development | 3 | 83.00 |
| Python Programming | 3 | 82.33 |

Software Engineering has 2 enrollments, so it is excluded by `HAVING COUNT(...) >= 3`.

## Full course report
| Course | Total students | Average marks |
|---|---:|---:|
| Java Programming | 4 | 87.75 |
| Database Management | 3 | 84.33 |
| Web Development | 3 | 83.00 |
| Python Programming | 3 | 82.33 |
| Software Engineering | 2 | 77.50 |

## Transaction results
After COMMIT:
| Account | Balance |
|---|---:|
| Arun | 4000.00 |
| Priya | 4000.00 |

After ROLLBACK, balances remain:
| Account | Balance |
|---|---:|
| Arun | 4000.00 |
| Priya | 4000.00 |

Note: These are expected results based on the supplied INSERT statements. Run the SQL yourself and capture screenshots for submission.
