package org.example.course_management_system.controller;

import org.example.course_management_system.model.Course;
import org.example.course_management_system.payload.ApiResponse;
import org.example.course_management_system.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    @Autowired
    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {

        ApiResponse<List<Course>> response =
                new ApiResponse<>(
                        true,
                        "Get all courses successfully",
                        service.getAllCourses()
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(
            @PathVariable long id) {

        try {

            Course course = service.getCourseById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Course found",
                            course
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
    public ResponseEntity<ApiResponse<Course>> createCourse(
            @RequestBody Course course) {

        Course newCourse = service.createCourse(course);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Course created successfully",
                                newCourse
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(
            @PathVariable long id,
            @RequestBody Course course) {

        try {

            Course updated = service.updateCourse(id, course);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Course updated successfully",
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
    public ResponseEntity<ApiResponse<Course>> deleteCourse(
            @PathVariable long id) {

        try {

            Course deleted = service.deleteCourseById(id);

            return ResponseEntity.ok(
                    new ApiResponse<>(
                            true,
                            "Course deleted successfully",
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