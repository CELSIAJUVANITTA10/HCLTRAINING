package com.hcl.assignment8;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    private final GradeCalculator gradeCalculator;

    public GradeController(GradeCalculator gradeCalculator) {
        this.gradeCalculator = gradeCalculator;
    }

    @GetMapping("/{marks}")
    public ResponseEntity<Map<String, Object>> getGrade(@PathVariable int marks) {
        try {
            String grade = gradeCalculator.calculateGrade(marks);
            return ResponseEntity.ok(Map.of("marks", marks, "grade", grade));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }
}
