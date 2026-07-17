package org.example.course_management_system.service;

import org.example.course_management_system.model.Enrollment;
import org.example.course_management_system.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repository;

    @Autowired
    public EnrollmentService(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public List<Enrollment> getAllEnrollments() {
        return repository.findAll();
    }

    public Enrollment getEnrollmentById(long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Enrollment not found"));
    }

    public Enrollment createEnrollment(Enrollment enrollment) {
        return repository.create(enrollment);
    }

    public Enrollment updateEnrollment(long id, Enrollment enrollment) {
        return repository.update(id, enrollment);
    }

    public Enrollment deleteEnrollmentById(long id) {
        return repository.deleteById(id);
    }
}