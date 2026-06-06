package com.example.demo.material;

import com.example.demo.User;
import com.example.demo.UserService;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
public class MaterialController {

    @Autowired
    private MaterialService materialService;

    @Autowired
    private UserService userService;

    // ✅ Admin uploads materials
    @PostMapping("/admin/materials/upload")
    public String uploadMaterial(@RequestParam("title") String title,
                                 @RequestParam("file") MultipartFile file,
                                 @RequestParam("course") String course,
                                 @RequestParam("year") String year,
                                 Model model) {
        try {
            materialService.saveMaterial(title, file, course, year);
            model.addAttribute("uploadSuccess", true);
        } catch (IOException e) {
            model.addAttribute("uploadError", "Upload failed!");
        }

        model.addAttribute("exams", userService.getAllExams());
        model.addAttribute("materials", materialService.getAllMaterials());
        return "admin-dashboard";
    }


    

    

    // ✅ File download by student
    @GetMapping("/student/materials/{id}/download")
    public void downloadMaterial(@PathVariable Long id, HttpServletResponse response) throws IOException {
        Material material = materialService.getMaterialById(id);

        response.setContentType(material.getContentType());
        response.setHeader("Content-Disposition", "attachment; filename=" + material.getFilename());
        response.getOutputStream().write(material.getData());
        response.getOutputStream().flush();
    }
    
 // ✅ Admin deletes a material
    @GetMapping("/admin/materials/delete/{id}")
    public String deleteMaterial(@PathVariable Long id, Model model) {
        materialService.deleteMaterialById(id);

        // Re-populate dashboard model data
        model.addAttribute("exams", userService.getAllExams());
        model.addAttribute("materials", materialService.getAllMaterials());
        model.addAttribute("deleteSuccess", true);

        return "admin-dashboard";
    }

}
