package com.example.demopr.controller;

import com.example.demopr.model.Role;
import com.example.demopr.model.User;
import com.example.demopr.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/auth/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                               @RequestParam String password,
                               @RequestParam(defaultValue = "STUDENT") Role role,
                               Model model) {

        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "Пользователь уже существует");
            return "register";
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        userRepository.save(user);

        return "redirect:/auth/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, @RequestParam(required = false) String username) {
        model.addAttribute("username", username != null ? username : "User");
        return "dashboard";
    }
}
