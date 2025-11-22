package com.example.demopr.controller;

import com.example.demopr.model.Professor;
import com.example.demopr.model.Department;
import com.example.demopr.repository.ProfessorRepository;
import com.example.demopr.repository.DepartmentRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/professors")
public class ProfessorController {

    private final ProfessorRepository professorRepository;
    private final DepartmentRepository departmentRepository;

    public ProfessorController(ProfessorRepository professorRepository, DepartmentRepository departmentRepository) {
        this.professorRepository = professorRepository;
        this.departmentRepository = departmentRepository;
    }

    // ===== Список преподавателей =====
    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR','STUDENT')")
    @GetMapping
    public String listProfessors(Model model) {
        List<Professor> professors = professorRepository.findAll();
        model.addAttribute("professors", professors);
        return "professors"; // professors.html
    }

    // ===== Форма создания нового преподавателя =====
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("professor", new Professor());
        model.addAttribute("departments", departmentRepository.findAll());
        return "professors_form"; // professors_form.html
    }

    // ===== Сохранение нового преподавателя =====
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/save")
    public String saveProfessor(@ModelAttribute Professor professor) {
        professorRepository.save(professor);
        return "redirect:/professors";
    }

    // ===== Форма редактирования преподавателя =====
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Professor prof = professorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid professor Id:" + id));
        model.addAttribute("professor", prof);
        model.addAttribute("departments", departmentRepository.findAll());
        return "professors_form";
    }

    // ===== Обновление преподавателя =====
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/update/{id}")
    public String updateProfessor(@PathVariable Long id, @ModelAttribute Professor professor) {
        Professor prof = professorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid professor Id:" + id));
        prof.setName(professor.getName());
        prof.setEmail(professor.getEmail());
        prof.setDepartment(professor.getDepartment());
        professorRepository.save(prof);
        return "redirect:/professors";
    }

    // ===== Удаление преподавателя =====
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/delete/{id}")
    public String deleteProfessor(@PathVariable Long id) {
        professorRepository.deleteById(id);
        return "redirect:/professors";
    }
}
