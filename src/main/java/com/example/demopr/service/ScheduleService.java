package com.example.demopr.service;

import com.example.demopr.model.Schedule;
import com.example.demopr.repository.ScheduleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ScheduleService {

    private final ScheduleRepository repository;

    public ScheduleService(ScheduleRepository repository) {
        this.repository = repository;
    }

    public List<Schedule> getAll() {
        return repository.findAll();
    }

    public Optional<Schedule> getById(Long id) {
        return repository.findById(id);
    }

    public Schedule create(Schedule s) {
        if (s.getTime() == null || s.getTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Время занятия должно быть в будущем");
        }
        return repository.save(s);
    }

    public Schedule update(Schedule s) {
        return repository.save(s);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
