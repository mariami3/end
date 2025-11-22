package com.example.demopr.service;

import com.example.demopr.model.Enrollment;
import com.example.demopr.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repository;

    public EnrollmentService(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public List<Enrollment> getAll() {
        return repository.findAll();
    }

    public Optional<Enrollment> getById(Long id) {
        return repository.findById(id);
    }

    public Enrollment create(Enrollment e) {
        if (e.getGrade() != null && (e.getGrade() < 0 || e.getGrade() > 100)) {
            throw new IllegalArgumentException("Оценка должна быть от 0 до 100");
        }
        return repository.save(e);
    }

    public Enrollment update(Enrollment e) {
        return repository.save(e);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
