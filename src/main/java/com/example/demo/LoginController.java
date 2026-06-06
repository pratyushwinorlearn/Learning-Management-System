package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/admin-login")
    public String showAdminLogin() {
        return "admin-login"; 
    }

    @GetMapping("/login")
    public String showStudentLogin() {
        return "Login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "Registration"; 
    }
}
