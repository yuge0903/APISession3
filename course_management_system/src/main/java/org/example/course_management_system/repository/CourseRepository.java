package org.example.course_management_system.repository;

import org.example.course_management_system.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {

        courses.add(new Course(1, "Java Core", "OPEN", 1));
        courses.add(new Course(2, "Spring Boot", "OPEN", 2));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(long id) {

        return courses.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
    }

    public Course create(Course course) {

        courses.add(course);

        return course;
    }

    public Course update(long id, Course newCourse) {

        Course oldCourse = findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));

        oldCourse.setTitle(newCourse.getTitle());
        oldCourse.setStatus(newCourse.getStatus());
        oldCourse.setInstructorId(newCourse.getInstructorId());

        return oldCourse;
    }

    public Course deleteById(long id) {

        Course course = findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));

        courses.remove(course);

        return course;
    }

}