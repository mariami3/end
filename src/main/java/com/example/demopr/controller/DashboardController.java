package com.example.demopr.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/")
    public String home(Authentication authentication, Model model) {
        // Получаем имя пользователя из Spring Security
        String username = authentication.getName();
        String role = authentication.getAuthorities().stream()
                .findFirst()
                .map(Object::toString)
                .orElse("USER");

        model.addAttribute("username", username);
        model.addAttribute("role", role);

        return "dashboard"; // dashboard.html
    }
}
