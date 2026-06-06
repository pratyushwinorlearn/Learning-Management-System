package com.example.demo.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/exams")
@CrossOrigin("*")
public class ExamController {

    @Autowired
    private ExamService examService;

    
    @GetMapping
    public List<Exam> getAllExams() {
        return examService.getAllExams();
    }

    
    @PostMapping("/add")
    public ResponseEntity<Exam> addExam(@RequestBody Exam exam) {
        Exam savedExam = examService.saveExam(exam); 
        return ResponseEntity.ok(savedExam);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Exam> getExamById(@PathVariable Long id) {
        Exam exam = examService.getExamById(id);
        if (exam == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(exam);
    }

    
    @GetMapping("/published")
    public List<Exam> getPublishedExams() {
        return examService.getPublishedExams();
    }

    
    @PutMapping("/publish/{id}")
    public ResponseEntity<String> publishExam(@PathVariable Long id) {
        boolean published = examService.publishExam(id);
        if (published) {
            return ResponseEntity.ok("Exam published successfully");
        }
        return ResponseEntity.badRequest().body("Exam not found");
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExam(@PathVariable Long id) {
        if (examService.getExamById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        examService.deleteExam(id);
        return ResponseEntity.ok("Exam deleted successfully");
    }
}
