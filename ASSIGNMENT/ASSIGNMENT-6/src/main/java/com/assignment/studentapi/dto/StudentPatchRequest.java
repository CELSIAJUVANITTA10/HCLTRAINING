package com.assignment.studentapi.dto;

import jakarta.validation.constraints.*;

public record StudentPatchRequest(
    @Size(min = 1, max = 100, message = "Name must contain 1 to 100 characters")
    String name,

    @Email(message = "Email must be valid")
    @Size(max = 150, message = "Email must not exceed 150 characters")
    String email,

    @Size(min = 1, max = 60, message = "Department must contain 1 to 60 characters")
    String department,

    @Min(value = 16, message = "Age must be at least 16")
    @Max(value = 100, message = "Age must not exceed 100")
    Integer age
) {}
