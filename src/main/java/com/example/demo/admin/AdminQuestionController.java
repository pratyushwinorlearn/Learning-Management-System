package com.example.demo.admin;

import com.example.demo.exam.Exam;
import com.example.demo.exam.ExamRepository;
import com.example.demo.question.Question;
import com.example.demo.question.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/questions")
public class AdminQuestionController {

    @Autowired private QuestionRepository questionRepo;
    @Autowired private ExamRepository examRepo;

    @GetMapping("/add")
    public String showAddQuestionForm(@RequestParam Long examId, Model model) {
        Exam exam = examRepo.findById(examId).orElseThrow(() -> new IllegalArgumentException("Invalid exam ID: " + examId));
        Question question = new Question();
        question.setExam(exam);

        model.addAttribute("question", question);
        return "question-form";
    }

    @PostMapping("/save")
    public String saveQuestion(@ModelAttribute Question question) {
        questionRepo.save(question);
        return "redirect:/admin/exams/" + question.getExam().getId() + "/questions";
    }

    @GetMapping("/edit/{id}")
    public String showEditQuestionForm(@PathVariable Long id, Model model) {
        Question question = questionRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid question ID: " + id));
        model.addAttribute("question", question);
        return "question-form";
    }

    @PostMapping("/update")
    public String updateQuestion(@ModelAttribute Question question) {
        questionRepo.save(question);
        return "redirect:/admin/exams/" + question.getExam().getId() + "/questions";
    }

    @GetMapping("/delete/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        Question question = questionRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid question ID: " + id));
        Long examId = question.getExam().getId();
        questionRepo.deleteById(id);
        return "redirect:/admin/exams/" + examId + "/questions";
    }
}
