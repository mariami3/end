package com.example.demopr.controller;

import com.example.demopr.model.Exam;
import com.example.demopr.repository.ClassroomRepository;
import com.example.demopr.repository.CourseRepository;
import com.example.demopr.repository.ExamRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/exams")
public class ExamController {

    private final ExamRepository examRepository;
    private final CourseRepository courseRepository;
    private final ClassroomRepository classroomRepository;

    public ExamController(ExamRepository examRepository,
                          CourseRepository courseRepository,
                          ClassroomRepository classroomRepository) {
        this.examRepository = examRepository;
        this.courseRepository = courseRepository;
        this.classroomRepository = classroomRepository;
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR','STUDENT')")
    @GetMapping
    public String list(Model model) {
        model.addAttribute("exams", examRepository.findAll());
        return "exams";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("exam", new Exam());
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("classrooms", classroomRepository.findAll());
        return "exams_form";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @PostMapping("/save")
    public String save(@ModelAttribute Exam exam) {
        examRepository.save(exam);
        return "redirect:/exams";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Exam exam = examRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid exam id: " + id));

        model.addAttribute("exam", exam);
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("classrooms", classroomRepository.findAll());

        return "exams_form";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Exam updated) {
        Exam exam = examRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid exam id: " + id));

        exam.setCourse(updated.getCourse());
        exam.setClassroom(updated.getClassroom());
        exam.setExamDate(updated.getExamDate());

        examRepository.save(exam);

        return "redirect:/exams";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        examRepository.deleteById(id);
        return "redirect:/exams";
    }
}
