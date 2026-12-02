
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

class Student {

    private int studentId;
    private String name;
    private double marks;

    Student(int studentId, String name, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }
}

public class StudentFilter {

    public static void main(String[] args) {

        // Store 10 students in ArrayList
        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", 85));
        students.add(new Student(102, "Priya", 45));
        students.add(new Student(103, "Kavin", 72));
        students.add(new Student(104, "Divya", 38));
        students.add(new Student(105, "Rahul", 90));
        students.add(new Student(106, "Meena", 55));
        students.add(new Student(107, "Vijay", 49));
        students.add(new Student(108, "Nisha", 67));
        students.add(new Student(109, "Surya", 30));
        students.add(new Student(110, "Anu", 78));

        // Predicate: Check whether marks >= 50
        Predicate<Student> passed =
            student -> student.getMarks() >= 50;

        // Function: Convert Student into display string
        Function<Student, String> display =
            student -> "ID: " + student.getStudentId()
                    + " | Name: " + student.getName()
                    + " | Marks: " + student.getMarks();

        // Consumer: Print the display string
        Consumer<String> printer =
            result -> System.out.println(result);

        System.out.println("Students who scored 50 or above:");
        System.out.println("--------------------------------");

        // Filter, convert and print
        students.stream()
                .filter(passed)
                .map(display)
                .forEach(printer);
    }
}
