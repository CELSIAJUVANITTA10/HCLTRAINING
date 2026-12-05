
package com.hcl.assignment4;

public class StudentApp {

    public static void main(String[] args) {

        Student student1 = new Student(101, "Arun", 85);
        Student student2 = new Student(102, "Priya", 40);
        Student student3 = new Student(103, "Kumar", 95);
        Student student4 = new Student(104, "TestStudent", 75);

        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");

        student1.displayDetails();
        System.out.println();

        student2.displayDetails();
        System.out.println();

        student3.displayDetails();
        student4.displayDetails();

        

    }
}
