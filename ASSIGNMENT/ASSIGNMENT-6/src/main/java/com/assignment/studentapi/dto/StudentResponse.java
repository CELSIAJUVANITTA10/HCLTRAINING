package com.assignment.studentapi.dto;

import com.assignment.studentapi.entity.Student;

public record StudentResponse(Long id, String name, String email, String department, Integer age) {
    public static StudentResponse from(Student student) {
        return new StudentResponse(student.getId(), student.getName(), student.getEmail(),
                student.getDepartment(), student.getAge());
    }
}
