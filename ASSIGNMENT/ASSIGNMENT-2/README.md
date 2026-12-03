
# Student Analytics Using Java Stream API

## Aim
To develop a Java program that performs student data analysis using Stream API, Optional, Switch Expressions, and Text Blocks.

## Concepts Used

1. **Arrays.asList():** Creates a list containing 10 student objects.
2. **Stream API:** Processes student records efficiently.
3. **filter():** Filters students based on their marks.
4. **count():** Counts the number of passed students.
5. **mapToDouble():** Converts student marks into a DoubleStream.
6. **max():** Finds the highest mark.
7. **average():** Calculates the average mark.
8. **Optional:** Handles the possibility of a student not being found.
9. **findFirst():** Finds the first matching student.
10. **Switch Expression:** Assigns grades based on student marks.
11. **Text Blocks:** Generates a formatted student report.
12. **formatted():** Inserts calculated values into the report.

## Program Explanation

1. Create a Student class with ID, name, and marks.
2. Use a switch expression to calculate each student's grade.
3. Store 10 student records using Arrays.asList().
4. Calculate the number of passed students using filter() and count().
5. Find the highest mark using mapToDouble() and max().
6. Calculate the average mark using average().
7. Search for a student using Optional and findFirst().
8. Generate a formatted report using Text Blocks.
9. Display individual student details with their grades.

## Grade Calculation

- 90 and above: A+
- 80–89: A
- 70–79: B
- 60–69: C
- 50–59: D
- Below 50: F

## How to Compile and Run

```bash
javac StudentAnalytics.java
java StudentAnalytics
```

## Expected Result

- Total Students: 10
- Passed Students: 6
- Highest Mark: 90.0
- Average Mark: 60.90
- Student ID 115 is not found.
- Individual student grades are displayed.

## Conclusion

Thus, the Student Analytics program successfully performs student data analysis using Java Stream API, Optional, Switch Expressions, and Text Blocks.
