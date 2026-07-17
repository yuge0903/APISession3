package org.example.course_management_system.repository;

import org.example.course_management_system.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {

        instructors.add(new Instructor(1, "Nguyen Van A", "a@gmail.com"));
        instructors.add(new Instructor(2, "Tran Thi B", "b@gmail.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Optional<Instructor> findById(long id) {

        return instructors.stream()
                .filter(i -> i.getId() == id)
                .findFirst();
    }

    public Instructor create(Instructor instructor) {

        instructors.add(instructor);

        return instructor;
    }

    public Instructor update(long id, Instructor newInstructor) {

        Instructor oldInstructor = findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        oldInstructor.setName(newInstructor.getName());
        oldInstructor.setEmail(newInstructor.getEmail());

        return oldInstructor;
    }

    public Instructor deleteById(long id) {

        Instructor instructor = findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));

        instructors.remove(instructor);

        return instructor;
    }

}