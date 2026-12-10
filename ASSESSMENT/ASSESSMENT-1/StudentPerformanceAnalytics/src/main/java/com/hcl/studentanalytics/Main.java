
package com.hcl.studentanalytics;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // 1. Create 10 student records using immutable List
        List<Student> students = List.of(
                new Student(101, "Arun", "CSE", 5, 90, 85, 95),
                new Student(102, "Priya", "IT", 5, 75, 80, 85),
                new Student(103, "Kumar", "CSE", 5, 60, 65, 70),
                new Student(104, "Divya", "ECE", 5, 95, 92, 90),
                new Student(105, "Ravi", "IT", 5, 80, 75, 85),
                new Student(106, "Meena", "CSE", 5, 88, 90, 92),
                new Student(107, "Karthik", "ECE", 5, 55, 60, 65),
                new Student(108, "Nisha", "IT", 5, 92, 95, 90),
                new Student(109, "Sanjay", "CSE", 5, 70, 75, 80),
                new Student(110, "Anu", "ECE", 5, 85, 88, 90)
        );

        System.out.println("========== STUDENT PERFORMANCE ANALYTICS ==========");

        // 2. Display all students
        System.out.println("\n--- ALL STUDENTS ---");

        students.forEach(System.out::println);

        // 3. Filter students scoring above 75%
        System.out.println("\n--- STUDENTS SCORING ABOVE 75% ---");

        Predicate<Student> highPerformer =
                student -> student.getPercentage() > 75;

        students.stream()
                .filter(highPerformer)
                .forEach(System.out::println);

        // 4. Calculate overall average
        System.out.println("\n--- OVERALL AVERAGE ---");

        double overallAverage = students.stream()
                .mapToDouble(Student::getAverage)
                .average()
                .orElse(0.0);

        System.out.printf("Overall Average: %.2f%n", overallAverage);

        // 5. Find highest total marks
        System.out.println("\n--- TOPPER ---");

        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(Student::getTotalMarks));

        topper.ifPresent(System.out::println);

        // 6. Group students by department
        System.out.println("\n--- DEPARTMENT-WISE GROUPING ---");

        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment
                        ));

        departmentGroups.forEach((department, studentList) -> {

            System.out.println("\nDepartment: " + department);

            studentList.forEach(System.out::println);
        });

        // 7. Sort students by total marks in descending order
        System.out.println("\n--- SORTED BY TOTAL MARKS ---");

        students.stream()
                .sorted(
                        Comparator.comparingDouble(Student::getTotalMarks)
                                .reversed()
                )
                .forEach(System.out::println);

        // 8. Search student using Optional
        System.out.println("\n--- SEARCH STUDENT ---");

        int searchId = 105;

        Optional<Student> searchedStudent = students.stream()
                .filter(student -> student.getStudentId() == searchId)
                .findFirst();

        searchedStudent.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Student not found!")
        );

        // 9. Department-wise performance report
        System.out.println("\n--- DEPARTMENT PERFORMANCE REPORT ---");

        departmentGroups.forEach((department, studentList) -> {

            double departmentAverage = studentList.stream()
                    .mapToDouble(Student::getAverage)
                    .average()
                    .orElse(0.0);

            double highestMarks = studentList.stream()
                    .mapToDouble(Student::getTotalMarks)
                    .max()
                    .orElse(0.0);

            System.out.printf(
                    "%s | Students: %d | Average: %.2f | Highest Total: %.2f%n",
                    department,
                    studentList.size(),
                    departmentAverage,
                    highestMarks
            );
        });

        // 10. Smart Student Insights
        System.out.println("\n--- SMART STUDENT INSIGHTS ---");

        students.forEach(student -> {

            String weakestSubject;

            if (student.getJavaMarks() <= student.getSqlMarks()
                    && student.getJavaMarks() <= student.getPythonMarks()) {

                weakestSubject = "Java";

            } else if (student.getSqlMarks() <= student.getPythonMarks()) {

                weakestSubject = "SQL";

            } else {

                weakestSubject = "Python";
            }

            System.out.println(
                    student.getStudentName()
                            + " | Performance: " + student.getPerformance()
                            + " | Needs improvement in: " + weakestSubject
            );
        });

        // 11. Asynchronous processing using CompletableFuture
        System.out.println("\n--- ASYNCHRONOUS DEPARTMENT REPORT ---");

        CompletableFuture<Map<String, Double>> asyncReport =
                CompletableFuture.supplyAsync(() ->

                        students.stream()
                                .collect(Collectors.groupingBy(
                                        Student::getDepartment,
                                        Collectors.averagingDouble(
                                                Student::getPercentage
                                        )
                                ))
                );

        asyncReport.thenAccept(report -> {

            System.out.println("Department averages calculated asynchronously:");

            report.forEach((department, average) ->
                    System.out.printf("%s: %.2f%%%n", department, average)
            );

        }).join();

        // 12. Immutable collection information
        System.out.println("\n--- COLLECTION INFORMATION ---");

        System.out.println("Total students: " + students.size());
        System.out.println("Student list created using List.of().");
        System.out.println("The list cannot be modified.");

        System.out.println("\n========== ANALYTICS COMPLETED ==========");
    }
}
