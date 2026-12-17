package com.assignment.studentapi.service;

import com.assignment.studentapi.dto.*;
import com.assignment.studentapi.entity.Student;
import com.assignment.studentapi.exception.*;
import com.assignment.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getAll() {
        return repository.findAll().stream().map(StudentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse getById(Long id) {
        return StudentResponse.from(findStudent(id));
    }

    public StudentResponse create(StudentRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }
        Student student = new Student(request.name(), request.email(), request.department(), request.age());
        return StudentResponse.from(repository.save(student));
    }

    public StudentResponse replace(Long id, StudentRequest request) {
        Student student = findStudent(id);
        if (!student.getEmail().equalsIgnoreCase(request.email())
                && repository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }
        student.setName(request.name());
        student.setEmail(request.email());
        student.setDepartment(request.department());
        student.setAge(request.age());
        return StudentResponse.from(repository.save(student));
    }

    public StudentResponse patch(Long id, StudentPatchRequest request) {
        Student student = findStudent(id);
        if (request.email() != null && !student.getEmail().equalsIgnoreCase(request.email())
                && repository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }
        if (request.name() != null) student.setName(request.name());
        if (request.email() != null) student.setEmail(request.email());
        if (request.department() != null) student.setDepartment(request.department());
        if (request.age() != null) student.setAge(request.age());
        return StudentResponse.from(repository.save(student));
    }

    public void delete(Long id) {
        repository.delete(findStudent(id));
    }

    private Student findStudent(Long id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }
}
