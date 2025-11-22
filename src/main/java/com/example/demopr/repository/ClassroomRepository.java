package com.example.demopr.repository;

import com.example.demopr.model.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ClassroomRepository extends JpaRepository<Classroom, Long> {}

