package com.example.demo;

import com.example.demo.exam.ExamService;
import com.example.demo.material.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private ExamService examService;
    
    @Autowired
    private MaterialService materialService;

    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("exams", examService.getAllExams());
        model.addAttribute("materials", materialService.getAllMaterials());

        return "admin-dashboard"; // templates/admin-dashboard.html
    }
}
