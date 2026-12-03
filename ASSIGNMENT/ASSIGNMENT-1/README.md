
# Student Filter Using Java Functional Interfaces and Streams

## Aim
To develop a Java program that stores 10 student records in an ArrayList and filters students who scored 50 or above using Java Functional Interfaces and Stream API.

## Concepts Used

1. **ArrayList:** Stores 10 Student objects.
2. **Predicate:** Checks whether student marks are greater than or equal to 50.
3. **Function:** Converts Student objects into formatted display strings.
4. **Consumer:** Prints the student details.
5. **Stream API:** Processes student records using filter(), map(), and forEach().

## Program Explanation

1. Create an ArrayList to store 10 students.
2. Add student ID, name, and marks.
3. Create a Predicate to check whether marks >= 50.
4. Create a Function to convert student details into a String.
5. Create a Consumer to print the formatted details.
6. Use the Stream API to filter, convert, and display the students.

## Stream Operations

- filter(): Selects students who scored 50 or above.
- map(): Converts student objects into display strings.
- forEach(): Prints the filtered student details.

## Expected Result

The program displays only students who scored 50 or above.

Students who scored below 50 are excluded.

## How to Compile and Run

```bash
javac StudentFilter.java
java StudentFilter
```

## Conclusion

Thus, the Java program successfully filters students based on their marks using Predicate, Function, Consumer, and Stream API.
