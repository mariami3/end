package com.example.demopr.service;

import com.example.demopr.model.Student;
import com.example.demopr.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Optional<Student> getById(Long id) {
        return repository.findById(id);
    }

    public Student create(Student s) {
        if (s.getName() == null || s.getName().isBlank()) {
            throw new IllegalArgumentException("Имя студента обязательно");
        }
        if (s.getAge() < 16 || s.getAge() > 100) {
            throw new IllegalArgumentException("Возраст студента должен быть от 16 до 100");
        }
        return repository.save(s);
    }

    public Student update(Student s) {
        return repository.save(s);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
