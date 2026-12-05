
package com.hcl.assignment4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    void testStudentDetails() {

        Student student = new Student(101, "Arun", 85);

        assertEquals(101, student.getId());
        assertEquals("Arun", student.getName());
        assertEquals(85, student.getMarks());
    }

    @Test
    void testStudentGrade() {

        Student student = new Student(101, "Arun", 85);

        assertEquals("B", student.getGrade());
    }

    @Test
    void testFailGrade() {

        Student student = new Student(102, "Priya", 40);

        assertEquals("Fail", student.getGrade());
    }
}
