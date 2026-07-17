package org.example.course_management_system.controller;

import org.example.course_management_system.model.Enrollment;
import org.example.course_management_system.payload.ApiResponse;
import org.example.course_management_system.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    @Autowired
    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> getAllEnrollments() {

        ApiResponse<List<Enrollment>> response =
                new ApiResponse<>(
                        true,
                        "Get all enrollments successfully",
                        service.getAllEnrollments()
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> getEnrollmentById(
            @PathVariable long id) {

        try {

            Enrollment enrollment = service.getEnrollmentById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Enrollment found",
                            enrollment
                    )
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(
                            new ApiResponse<>(
                                    false,
                                    e.getMessage(),
                                    null
                            )
                    );
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> createEnrollment(
            @RequestBody Enrollment enrollment) {

        Enrollment newEnrollment = service.createEnrollment(enrollment);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Enrollment created successfully",
                                newEnrollment
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> updateEnrollment(
            @PathVariable long id,
            @RequestBody Enrollment enrollment) {

        try {

            Enrollment updated = service.updateEnrollment(id, enrollment);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Enrollment updated successfully",
                            updated
                    )
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(
                            new ApiResponse<>(
                                    false,
                                    e.getMessage(),
                                    null
                            )
                    );
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> deleteEnrollment(
            @PathVariable long id) {

        try {

            Enrollment deleted = service.deleteEnrollmentById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Enrollment deleted successfully",
                            deleted
                    )
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(
                            new ApiResponse<>(
                                    false,
                                    e.getMessage(),
                                    null
                            )
                    );
        }
    }
}