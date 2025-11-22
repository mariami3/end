package com.example.demopr.dto;

import com.example.demopr.model.Role;

public class RegisterRequest {
    private String username;
    private String password;
    private Role role; // необязательный, если не указан → STUDENT

    public RegisterRequest() {}

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}
