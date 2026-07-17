package org.example.course_management_system.service;

import org.example.course_management_system.model.Course;
import org.example.course_management_system.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repository;

    @Autowired
    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public Course getCourseById(long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found"));
    }

    public Course createCourse(Course course) {
        return repository.create(course);
    }

    public Course updateCourse(long id, Course course) {
        return repository.update(id, course);
    }

    public Course deleteCourseById(long id) {
        return repository.deleteById(id);
    }
}