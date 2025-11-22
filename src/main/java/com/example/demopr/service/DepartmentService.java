package com.example.demopr.service;

import com.example.demopr.model.Department;
import com.example.demopr.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

    public List<Department> getAll() {
        return repository.findAll();
    }

    public Optional<Department> getById(Long id) {
        return repository.findById(id);
    }

    public Department create(Department d) {
        if (d.getName() == null || d.getName().isBlank()) {
            throw new IllegalArgumentException("Название департамента обязательно");
        }
        return repository.save(d);
    }

    public Department update(Department d) {
        return repository.save(d);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
