package com.example.demopr.controller;

import com.example.demopr.model.Classroom;
import com.example.demopr.model.Course;
import com.example.demopr.model.Schedule;
import com.example.demopr.repository.ClassroomRepository;
import com.example.demopr.repository.CourseRepository;
import com.example.demopr.repository.ScheduleRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/schedules")
public class ScheduleController {

    private final ScheduleRepository scheduleRepository;
    private final CourseRepository courseRepository;
    private final ClassroomRepository classroomRepository;

    public ScheduleController(ScheduleRepository scheduleRepository,
                              CourseRepository courseRepository,
                              ClassroomRepository classroomRepository) {
        this.scheduleRepository = scheduleRepository;
        this.courseRepository = courseRepository;
        this.classroomRepository = classroomRepository;
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR','STUDENT')")
    @GetMapping
    public String listSchedules(Model model) {
        model.addAttribute("schedules", scheduleRepository.findAll());
        return "schedules";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("schedule", new Schedule());
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("classrooms", classroomRepository.findAll());
        return "schedules_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Schedule schedule) {
        // Загружаем объекты по id
        Course course = courseRepository.findById(schedule.getCourse().getId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid course id"));
        Classroom classroom = classroomRepository.findById(schedule.getClassroom().getId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid classroom id"));

        schedule.setCourse(course);
        schedule.setClassroom(classroom);

        scheduleRepository.save(schedule);
        return "redirect:/schedules";
    }


    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Schedule schedule = scheduleRepository.findById(id).orElseThrow();
        model.addAttribute("schedule", schedule);
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("classrooms", classroomRepository.findAll());
        return "schedules_form";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Schedule s) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Занятие не найдено"));

        Course course = courseRepository.findById(s.getCourse().getId())
                .orElseThrow(() -> new IllegalArgumentException("Неверный ID курса"));
        Classroom classroom = classroomRepository.findById(s.getClassroom().getId())
                .orElseThrow(() -> new IllegalArgumentException("Неверный ID аудитории"));

        schedule.setCourse(course);
        schedule.setClassroom(classroom);
        schedule.setTime(s.getTime());

        scheduleRepository.save(schedule);
        return "redirect:/schedules";
    }

    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR')")
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        scheduleRepository.deleteById(id);
        return "redirect:/schedules";
    }
}
