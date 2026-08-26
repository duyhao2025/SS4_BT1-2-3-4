package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.ApiResponse;
import com.example.coursemanagement.dto.InstructorCreateRequest;
import com.example.coursemanagement.entity.Instructor;
import com.example.coursemanagement.service.InstructorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createInstructor(
            @RequestBody InstructorCreateRequest request) {

        instructorService.createInstructor(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Instructor created successfully",
                        null
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                instructorService.findInstructorById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<Instructor>> findAll() {

        return ResponseEntity.ok(
                instructorService.findAllInstructors()
        );
    }
}