package com.example.demopr.service;

import com.example.demopr.model.Exam;
import com.example.demopr.repository.ExamRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ExamService {

    private final ExamRepository repository;

    public ExamService(ExamRepository repository) {
        this.repository = repository;
    }

    public List<Exam> getAll() {
        return repository.findAll();
    }

    public Optional<Exam> getById(Long id) {
        return repository.findById(id);
    }

    public Exam create(Exam e) {
        if (e.getExamDate() == null || e.getExamDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Дата экзамена должна быть в будущем");
        }
        return repository.save(e);
    }

    public Exam update(Exam e) {
        return repository.save(e);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
