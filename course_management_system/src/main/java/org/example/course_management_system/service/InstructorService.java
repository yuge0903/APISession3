package org.example.course_management_system.service;

import org.example.course_management_system.model.Instructor;
import org.example.course_management_system.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository repository;

    @Autowired
    public InstructorService(InstructorRepository repository) {
        this.repository = repository;
    }

    public List<Instructor> getAllInstructors() {
        return repository.findAll();
    }

    public Instructor getInstructorById(long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Instructor not found"));
    }

    public Instructor createInstructor(Instructor instructor) {
        return repository.create(instructor);
    }

    public Instructor updateInstructor(long id, Instructor instructor) {
        return repository.update(id, instructor);
    }

    public Instructor deleteInstructorById(long id) {
        return repository.deleteById(id);
    }
}