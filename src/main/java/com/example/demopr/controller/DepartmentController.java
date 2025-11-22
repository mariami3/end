package com.example.demopr.controller;

import com.example.demopr.model.Department;
import com.example.demopr.repository.DepartmentRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentRepository repository;

    public DepartmentController(DepartmentRepository repository) {
        this.repository = repository;
    }

    // ===== Список отделов (Thymeleaf) =====
    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR','STUDENT')")
    @GetMapping
    public String listDepartments(Model model) {
        List<Department> departments = repository.findAll();
        model.addAttribute("departments", departments);
        return "departments"; // departments.html
    }

    // ===== Форма создания нового отдела =====
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("department", new Department());
        return "departments_form"; // departments_form.html
    }

    // ===== Сохранение нового отдела =====
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/save")
    public String saveDepartment(@ModelAttribute Department department) {
        repository.save(department);
        return "redirect:/departments";
    }

    // ===== Форма редактирования отдела =====
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Department dept = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid department Id:" + id));
        model.addAttribute("department", dept);
        return "departments_form";
    }

    // ===== Обновление отдела =====
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/update/{id}")
    public String updateDepartment(@PathVariable Long id, @ModelAttribute Department department) {
        Department dept = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid department Id:" + id));
        dept.setName(department.getName());
        repository.save(dept);
        return "redirect:/departments";
    }

    // ===== Удаление отдела =====
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/departments";
    }
}
