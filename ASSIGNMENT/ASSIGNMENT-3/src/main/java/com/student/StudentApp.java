package com.student;

public class StudentApp {

    public static void main(String[] args) {

        Student student = new Student(
            101,
            "Arun",
            "Computer Science"
        );

        student.displayDetails();
    }
}