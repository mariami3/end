package com.example.demopr.service;

import com.example.demopr.model.Classroom;
import com.example.demopr.repository.ClassroomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClassroomService {

    private final ClassroomRepository repository;

    public ClassroomService(ClassroomRepository repository) {
        this.repository = repository;
    }

    public List<Classroom> getAll() {
        return repository.findAll();
    }

    public Optional<Classroom> getById(Long id) {
        return repository.findById(id);
    }

    public Classroom create(Classroom c) {
        if (c.getCapacity() <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть больше 0");
        }
        return repository.save(c);
    }

    public Classroom update(Classroom c) {
        return repository.save(c);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
