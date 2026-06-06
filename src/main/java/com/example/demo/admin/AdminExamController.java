package com.example.demo.admin;

import com.example.demo.exam.Exam;
import com.example.demo.exam.ExamRepository;
import com.example.demo.result.ResultRepository;
import com.example.demo.question.Question;
import com.example.demo.question.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/exams")
public class AdminExamController {

    @Autowired
    private ExamRepository examRepo;
    
    @Autowired
    private ResultRepository resultRepo;


    @Autowired
    private QuestionRepository questionRepo;

    // ✅ Show form to create a new exam
    @GetMapping("/new")
    public String showCreateExamForm(Model model) {
        model.addAttribute("exam", new Exam());
        return "exam-form";
    }

    // ✅ Save a new exam
    @PostMapping("/save")
    public String saveExam(@ModelAttribute Exam exam) {
        examRepo.save(exam);
        return "redirect:/admin/dashboard";
    }

    // ✅ Show edit form
    @GetMapping("/edit/{id}")
    public String showEditExamForm(@PathVariable Long id, Model model) {
        Exam exam = examRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid exam ID: " + id));
        model.addAttribute("exam", exam);
        return "exam-form";
    }

    // ✅ Update exam
    @PostMapping("/update")
    public String updateExam(@ModelAttribute Exam updatedExam) {
        Exam existingExam = examRepo.findById(updatedExam.getId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid exam ID: " + updatedExam.getId()));

        // Preserve existing questions
        updatedExam.setQuestions(existingExam.getQuestions());

        examRepo.save(updatedExam);
        return "redirect:/admin/dashboard";
    }


    // ✅ DELETE exam (called from the Delete button)
    @GetMapping("/{id}/delete")
    public String deleteExam(@PathVariable Long id) {
        Exam exam = examRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid exam ID: " + id));

        // Delete results related to the exam
        resultRepo.deleteAll(resultRepo.findByExam(exam));

        // Now delete the exam safely
        examRepo.delete(exam);

        return "redirect:/admin/dashboard";
    }


    // ✅ Manage Questions for an exam
    @GetMapping("/{id}/questions")
    public String manageQuestions(@PathVariable Long id, Model model) {
        Exam exam = examRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid exam ID: " + id));
        List<Question> questions = questionRepo.findByExamId(id);
        model.addAttribute("exam", exam);
        model.addAttribute("questions", questions);
        model.addAttribute("question", new Question());
        return "manage-questions";
    }

    // ✅ Add question to exam
    @PostMapping("/{examId}/questions/add")
    public String addQuestion(@PathVariable Long examId, @ModelAttribute Question question) {
        Exam exam = examRepo.findById(examId)
                .orElseThrow(() -> new IllegalArgumentException("❌ Exam with ID " + examId + " not found in DB"));
        
        question.setExam(exam);
        questionRepo.save(question);

        return "redirect:/admin/exams/" + examId + "/questions";
    }

}
