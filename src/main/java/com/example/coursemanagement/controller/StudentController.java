package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.dto.StudentCreateRequest;
import com.example.coursemanagement.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createStudent(
            @RequestBody StudentCreateRequest request) {

        studentService.createStudent(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Student created successfully",
                        null
                )
        );
    }
}