package com.example.demopr.controller;

import com.example.demopr.model.Enrollment;
import com.example.demopr.repository.CourseRepository;
import com.example.demopr.repository.EnrollmentRepository;
import com.example.demopr.repository.StudentRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentController(EnrollmentRepository enrollmentRepository,
                                StudentRepository studentRepository,
                                CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR','STUDENT')")
    @GetMapping
    public String list(Model model) {
        model.addAttribute("enrollments", enrollmentRepository.findAll());
        return "enrollments";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("enrollment", new Enrollment());
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("courses", courseRepository.findAll());
        return "enrollments_form";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @PostMapping("/save")
    public String save(@ModelAttribute Enrollment enrollment) {
        enrollmentRepository.save(enrollment);
        return "redirect:/enrollments";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid enrollment id " + id));

        model.addAttribute("enrollment", enrollment);
        model.addAttribute("students", studentRepository.findAll());
        model.addAttribute("courses", courseRepository.findAll());
        return "enrollments_form";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Enrollment e) {
        Enrollment existing = enrollmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid enrollment id " + id));

        existing.setStudent(e.getStudent());
        existing.setCourse(e.getCourse());
        existing.setGrade(e.getGrade());

        enrollmentRepository.save(existing);

        return "redirect:/enrollments";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        enrollmentRepository.deleteById(id);
        return "redirect:/enrollments";
    }
}
