package com.example.demopr.service;

import com.example.demopr.model.Course;
import com.example.demopr.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public List<Course> getAll() {
        return repository.findAll();
    }

    public Optional<Course> getById(Long id) {
        return repository.findById(id);
    }

    public Course create(Course c) {
        if (c.getName() == null || c.getName().isBlank()) {
            throw new IllegalArgumentException("Название курса обязательно");
        }
        if (c.getDescription() == null || c.getDescription().isBlank()) {
            throw new IllegalArgumentException("Описание курса обязательно");
        }
        return repository.save(c);
    }

    public Course update(Course c) {
        return repository.save(c);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
