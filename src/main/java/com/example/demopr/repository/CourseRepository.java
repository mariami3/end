package com.example.demopr.repository;

import com.example.demopr.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CourseRepository extends JpaRepository<Course, Long> {}

