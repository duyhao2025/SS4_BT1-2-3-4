package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.dto.StudentEnrollmentRequest;
import com.example.coursemanagement.service.StudentEnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students-enrollments")
public class StudentEnrollmentController {

    private final StudentEnrollmentService studentEnrollmentService;

    public StudentEnrollmentController(
            StudentEnrollmentService studentEnrollmentService) {

        this.studentEnrollmentService = studentEnrollmentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> enrollStudent(
            @RequestBody StudentEnrollmentRequest request) {

        studentEnrollmentService.enrollStudent(
                request.getStudentId(),
                request.getCourseId()
        );

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Student enrolled successfully",
                        null
                )
        );
    }
}