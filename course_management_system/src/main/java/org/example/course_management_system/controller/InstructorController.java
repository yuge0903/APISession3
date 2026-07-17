package org.example.course_management_system.controller;

import org.example.course_management_system.model.Instructor;
import org.example.course_management_system.payload.ApiResponse;
import org.example.course_management_system.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService service;

    @Autowired
    public InstructorController(InstructorService service) {
        this.service = service;
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {

        ApiResponse<List<Instructor>> response =
                new ApiResponse<>(
                        true,
                        "Get all instructors successfully",
                        service.getAllInstructors()
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(
            @PathVariable long id) {

        try {

            Instructor instructor = service.getInstructorById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Instructor found",
                            instructor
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
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(
            @RequestBody Instructor instructor) {

        Instructor newInstructor = service.createInstructor(instructor);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Instructor created successfully",
                                newInstructor
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(
            @PathVariable long id,
            @RequestBody Instructor instructor) {

        try {

            Instructor updated = service.updateInstructor(id, instructor);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Instructor updated successfully",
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
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructor(
            @PathVariable long id) {

        try {

            Instructor deleted = service.deleteInstructorById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Instructor deleted successfully",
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