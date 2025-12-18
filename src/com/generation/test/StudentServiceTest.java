package com.generation.test;

import com.generation.model.Student;
import com.generation.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        studentService = new StudentService();
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Student 001, John Doe successfully found.")
    void findStudent() {

        Student student = studentService.findStudent("001");

        assertNotNull(student, "Student 001 not found");
        assertEquals("John Doe", student.getName(), "Name of the student is John Doe");

    }

    @org.junit.jupiter.api.Test
    @DisplayName("Student 001, 002 and 003 are subscribed to the platform")
    void isSubscribed() {
        assertTrue(studentService.isSubscribed("001"));
        assertTrue(studentService.isSubscribed("002"));
        assertTrue(studentService.isSubscribed("003"));
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Student 004 is NOT subscribed to the platform")
    void isNOTSubscribed() {
        assertFalse(studentService.isSubscribed("004"));

    }

}
