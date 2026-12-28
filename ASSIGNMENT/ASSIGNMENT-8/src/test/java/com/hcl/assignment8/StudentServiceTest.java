package com.hcl.assignment8;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    private StudentService studentService;

    @Captor
    private ArgumentCaptor<Student> studentCaptor;

    @BeforeEach
    void setUp() {
        studentService = new StudentService(studentRepository, new GradeCalculator());
    }

    @Test
    void registerStudent_savesStudentWithCalculatedGrade() {
        when(studentRepository.save(any(Student.class)))
                .thenReturn(new Student(1L, "Priya", 82, "A"));

        Student saved = studentService.registerStudent("  Priya  ", 82);

        assertEquals(1L, saved.id());
        assertEquals("A", saved.grade());
        verify(studentRepository).save(studentCaptor.capture());
        Student captured = studentCaptor.getValue();
        assertNull(captured.id());
        assertEquals("Priya", captured.name());
        assertEquals(82, captured.marks());
        assertEquals("A", captured.grade());
    }

    @Test
    void registerStudent_blankName_throwsAndDoesNotSave() {
        assertThrows(IllegalArgumentException.class, () -> studentService.registerStudent("  ", 75));
        verify(studentRepository, never()).save(any());
    }

    @Test
    void getStudent_missingId_throwsException() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> studentService.getStudent(99L));
    }
}
