
import java.util.*;
import java.util.stream.*;

class Student {

    private int id;
    private String name;
    private double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    // Switch expression to calculate grade
    public String getGrade() {

        return switch ((int) marks / 10) {
            case 10, 9 -> "A+";
            case 8 -> "A";
            case 7 -> "B";
            case 6 -> "C";
            case 5 -> "D";
            default -> "F";
        };
    }
}

public class StudentAnalytics {

    public static void main(String[] args) {

        // Create student collection
        List<Student> students = Arrays.asList(
            new Student(101, "Arun", 85),
            new Student(102, "Priya", 45),
            new Student(103, "Kavin", 72),
            new Student(104, "Divya", 38),
            new Student(105, "Rahul", 90),
            new Student(106, "Meena", 55),
            new Student(107, "Vijay", 49),
            new Student(108, "Nisha", 67),
            new Student(109, "Surya", 30),
            new Student(110, "Anu", 78)
        );

        // 1. Stream pipeline: passed student count
        long passedCount = students.stream()
                .filter(s -> s.getMarks() >= 50)
                .count();

        // 2. Highest mark
        double highestMark = students.stream()
                .mapToDouble(Student::getMarks)
                .max()
                .orElse(0.0);

        // 3. Average mark
        double averageMark = students.stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0.0);

        System.out.println("----- STUDENT ANALYTICS -----");

        System.out.println("Passed Students: " + passedCount);
        System.out.println("Highest Mark: " + highestMark);
        System.out.printf("Average Mark: %.2f%n", averageMark);

        // 4. Optional: Search for a student
        int searchId = 115;

        Optional<Student> result = students.stream()
                .filter(s -> s.getId() == searchId)
                .findFirst();

        result.ifPresentOrElse(
            student -> System.out.println(
                "\nStudent Found: " + student.getName()
                + ", Marks: " + student.getMarks()
            ),
            () -> System.out.println(
                "\nStudent with ID " + searchId + " not found."
            )
        );

        // 5. Text Block: Generate report
        String report = """
                =================================
                       STUDENT REPORT
                =================================
                Total Students : %d
                Passed Students: %d
                Highest Mark   : %.2f
                Average Mark   : %.2f
                =================================
                """.formatted(
                    students.size(),
                    passedCount,
                    highestMark,
                    averageMark
                );

        System.out.println(report);

        // 6. Display individual student grades
        System.out.println("----- STUDENT GRADES -----");

        students.forEach(student ->
            System.out.println(
                student.getId() + " | "
                + student.getName() + " | "
                + student.getMarks() + " | Grade: "
                + student.getGrade()
            )
        );
    }
}
