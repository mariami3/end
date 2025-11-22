package com.example.demopr.controller;

import com.example.demopr.model.Course;
import com.example.demopr.model.Professor;
import com.example.demopr.model.Department;
import com.example.demopr.repository.CourseRepository;
import com.example.demopr.repository.ProfessorRepository;
import com.example.demopr.repository.DepartmentRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseRepository courseRepository;
    private final ProfessorRepository professorRepository;
    private final DepartmentRepository departmentRepository;

    public CourseController(CourseRepository courseRepository,
                            ProfessorRepository professorRepository,
                            DepartmentRepository departmentRepository) {
        this.courseRepository = courseRepository;
        this.professorRepository = professorRepository;
        this.departmentRepository = departmentRepository;
    }

    // ===== Список курсов =====
    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR','STUDENT')")
    @GetMapping
    public String listCourses(Model model) {
        List<Course> courses = courseRepository.findAll();
        model.addAttribute("courses", courses);
        return "courses"; // courses.html
    }

    // ===== Форма создания нового курса =====
    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("professors", professorRepository.findAll());
        model.addAttribute("departments", departmentRepository.findAll());
        return "courses_form"; // courses_form.html
    }

    // ===== Сохранение нового курса =====
    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @PostMapping("/save")
    public String saveCourse(@ModelAttribute Course course) {
        courseRepository.save(course);
        return "redirect:/courses";
    }

    // ===== Форма редактирования курса =====
    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid course Id:" + id));
        model.addAttribute("course", course);
        model.addAttribute("professors", professorRepository.findAll());
        model.addAttribute("departments", departmentRepository.findAll());
        return "courses_form";
    }

    // ===== Обновление курса =====
    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @PostMapping("/update/{id}")
    public String updateCourse(@PathVariable Long id, @ModelAttribute Course course) {
        Course c = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid course Id:" + id));
        c.setName(course.getName());
        c.setDescription(course.getDescription());
        c.setProfessor(course.getProfessor());
        c.setDepartment(course.getDepartment());
        courseRepository.save(c);
        return "redirect:/courses";
    }

    // ===== Удаление курса =====
    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseRepository.deleteById(id);
        return "redirect:/courses";
    }
}
