# Assignment 5 – Schema Diagram

```mermaid
erDiagram
    STUDENTS ||--o{ ENROLLMENTS : "has"
    COURSES  ||--o{ ENROLLMENTS : "contains"

    STUDENTS {
        INT student_id PK
        VARCHAR first_name
        VARCHAR last_name
        VARCHAR email UK
        VARCHAR department
        INT age
    }

    COURSES {
        INT course_id PK
        VARCHAR course_name UK
        VARCHAR instructor
        DECIMAL course_fee
    }

    ENROLLMENTS {
        INT enrollment_id PK
        INT student_id FK
        INT course_id FK
        DATE enrollment_date
        DECIMAL marks
    }
```

## Relationship explanation
- One student can have zero or many enrollment records.
- One course can have zero or many enrollment records.
- Each enrollment belongs to exactly one student and one course.
- Therefore, Students and Courses have a many-to-many relationship, resolved through Enrollments.
