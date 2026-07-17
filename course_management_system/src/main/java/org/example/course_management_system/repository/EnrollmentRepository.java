package org.example.course_management_system.repository;

import org.example.course_management_system.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {

        enrollments.add(new Enrollment(1, "Nguyen Van C", 1));
        enrollments.add(new Enrollment(2, "Le Thi D", 2));
    }

    public List<Enrollment> findAll() {

        return enrollments;
    }

    public Optional<Enrollment> findById(long id) {

        return enrollments.stream()
                .filter(e -> e.getId() == id)
                .findFirst();
    }

    public Enrollment create(Enrollment enrollment) {

        enrollments.add(enrollment);

        return enrollment;
    }

    public Enrollment update(long id, Enrollment newEnrollment) {

        Enrollment oldEnrollment = findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Enrollment not found"));

        oldEnrollment.setStudentName(newEnrollment.getStudentName());
        oldEnrollment.setCourseId(newEnrollment.getCourseId());

        return oldEnrollment;
    }

    public Enrollment deleteById(long id) {

        Enrollment enrollment = findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Enrollment not found"));

        enrollments.remove(enrollment);

        return enrollment;
    }

}