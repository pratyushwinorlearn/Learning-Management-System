package com.example.demo.question;

import com.example.demo.exam.Exam;
import com.example.demo.exam.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;


import java.util.List;

@Controller
@RequestMapping("/admin/exams")
public class QuestionController {

    private final QuestionService questionService;
    private final ExamService examService;

    @Autowired
    public QuestionController(QuestionService questionService, ExamService examService) {
        this.questionService = questionService;
        this.examService = examService;
    }

    // ✅ Serve the Add Question Page (HTML view)
    @GetMapping("/{examId}/questions/add")
    public String showAddQuestionPage(@PathVariable Long examId, Model model) {
        Exam exam = examService.getExamById(examId);
        if (exam == null) {
            return "error/404"; // custom error page if exam not found
        }

        model.addAttribute("exam", exam);
        return "add-question"; // resolves to templates/add-question.html
    }

    // ✅ Save a Question (called via JS or form)
    @PostMapping("/{examId}/questions")
    @ResponseBody
    public String addQuestionToExam(
            @PathVariable Long examId,
            @Validated @RequestBody QuestionDTO dto) {

        Exam exam = examService.getExamById(examId);
        if (exam == null) {
            return "Exam not found";
        }

        dto.setExamId(examId);
        questionService.addQuestion(dto);
        return "Question added";
    }

    // ✅ API: Get all questions of an exam
    @GetMapping("/api/{examId}/questions")
    @ResponseBody
    public List<Question> getQuestionsForExam(@PathVariable Long examId) {
        return questionService.getQuestionsByExamId(examId);
    }
    @GetMapping("/student/exams/{id}/start")
    public String startExam(@PathVariable Long id, HttpServletResponse response, Model model) {
        Exam exam = examService.getExamById(id);
        model.addAttribute("exam", exam);

        // Prevent browser from caching the question page
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Expires", "0");

        return "exam-start"; // your question page
    }

}
