package com.hcl.assignment8;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final GradeCalculator gradeCalculator;

    public StudentService(StudentRepository studentRepository, GradeCalculator gradeCalculator) {
        this.studentRepository = studentRepository;
        this.gradeCalculator = gradeCalculator;
    }

    public Student registerStudent(String name, int marks) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }
        String grade = gradeCalculator.calculateGrade(marks);
        Student toSave = new Student(null, name.trim(), marks, grade);
        return studentRepository.save(toSave);
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }
}
