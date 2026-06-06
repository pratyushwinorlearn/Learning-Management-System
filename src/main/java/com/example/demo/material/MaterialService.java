package com.example.demo.material;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MaterialService {

    @Autowired
    private MaterialRepository materialRepository;

    // ✅ Save material with course and year info (used in Admin Upload)
    public Material saveMaterial(String title, MultipartFile file, String course, String year) throws IOException {
        Material material = new Material();
        material.setTitle(title);
        material.setFilename(file.getOriginalFilename());
        material.setContentType(file.getContentType());
        material.setData(file.getBytes());

        // Set file size safely
        material.setSize(file.getSize() > 0 ? file.getSize() : 0);

        // ✅ Set course and year
        material.setCourse(course);
        material.setYear(year);
        material.setUploadedAt(LocalDateTime.now());

        return materialRepository.save(material);
    }

    // ✅ Optional default method — not used in this case, but keep if needed
    public Material saveMaterial(String title, MultipartFile file) throws IOException {
        Material material = new Material();
        material.setTitle(title);
        material.setFilename(file.getOriginalFilename());
        material.setContentType(file.getContentType());
        material.setData(file.getBytes());
        material.setSize(file.getSize() > 0 ? file.getSize() : 0);

        material.setUploadedAt(LocalDateTime.now());

        return materialRepository.save(material);
    }

    // ✅ For Admin: Get all uploaded materials
    public List<Material> getAllMaterials() {
        return materialRepository.findAll();
    }

    // ✅ For Student: Only materials for their course and year
    public List<Material> getMaterialsForStudent(String course, String year) {
        return materialRepository.findByCourseAndYear(course, year);
    }
    public void deleteMaterialById(Long id) {
        materialRepository.deleteById(id);
    }


    // ✅ Download
    public Material getMaterialById(Long id) {
        return materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material not found"));
    }
}
