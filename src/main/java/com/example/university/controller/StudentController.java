package com.example.university.controller;

import com.example.university.exception.InvalidInputException;
import com.example.university.exception.StudentNotFoundException;
import com.example.university.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    private static final Map<Long, Student> studentDB = new HashMap<>();

    static {
        // Pre-populate with some test data
        studentDB.put(1L, new Student(1L, "Alice Johnson"));
        studentDB.put(2L, new Student(2L, "Bob Smith"));
        studentDB.put(3L, new Student(3L, "Charlie Brown"));
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {
        Long studentId;
        try {
            // Task 8: Test endpoint with invalid input format
            // If the user sends text instead of a number, a NumberFormatException will be thrown
            studentId = Long.parseLong(id);
        } catch (NumberFormatException e) {
            // Task 5: Handle a second custom exception
            throw new InvalidInputException("Invalid student ID format. ID must be a numeric value.");
        }

        // Task 2: Throw StudentNotFoundException when given student ID is invalid
        if (!studentDB.containsKey(studentId)) {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found.");
        }

        return studentDB.get(studentId);
    }
}
