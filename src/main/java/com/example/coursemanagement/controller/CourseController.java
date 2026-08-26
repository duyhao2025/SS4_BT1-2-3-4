package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.dto.CourseCreateRequest;
import com.example.coursemanagement.dto.CourseUpdateRequest;
import com.example.coursemanagement.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createCourse(
            @RequestBody CourseCreateRequest request) {

        courseService.createCourse(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Course created successfully",
                        null
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest request) {

        courseService.updateCourse(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Course updated successfully",
                        null
                )
        );
    }
}