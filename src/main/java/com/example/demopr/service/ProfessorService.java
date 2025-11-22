package com.example.demopr.service;

import com.example.demopr.model.Professor;
import com.example.demopr.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    private final ProfessorRepository repository;

    public ProfessorService(ProfessorRepository repository) {
        this.repository = repository;
    }

    public List<Professor> getAll() {
        return repository.findAll();
    }

    public Optional<Professor> getById(Long id) {
        return repository.findById(id);
    }

    public Professor create(Professor p) {
        if (p.getName() == null || p.getName().isBlank()) {
            throw new IllegalArgumentException("Имя профессора обязательно");
        }
        return repository.save(p);
    }

    public Professor update(Professor p) {
        return repository.save(p);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
