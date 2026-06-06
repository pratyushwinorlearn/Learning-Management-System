package com.example.demo.student;

import com.example.demo.material.Material;
import com.example.demo.notification.NotificationDTO;

import java.util.ArrayList;
import java.time.LocalDateTime;

import java.security.Principal;

import com.example.demo.CustomUserDetails;
import com.example.demo.User;
import com.example.demo.answersheet.AnswerRepository;
import com.example.demo.exam.Exam;
import com.example.demo.material.MaterialService;
import com.example.demo.exam.ExamService;
import com.example.demo.question.Question;
import com.example.demo.question.QuestionRepository;
import com.example.demo.UserRepository;
import com.example.demo.UserService;
import com.example.demo.answersheet.AnswerSheetDTO;
import com.example.demo.answersheet.Answer;
import com.example.demo.answersheet.AnswerSheetService;
import com.example.demo.result.Result;
import com.example.demo.result.ResultRepository;
import com.example.demo.result.ResultService;
import com.example.demo.result.ResultViewDTO;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;


import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/student")
public class StudentExamController {

    @Autowired
    private ExamService examService;
    
    @Autowired
    private MaterialService materialService;
    
    @Autowired
    private AnswerRepository answerRepository;

    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AnswerSheetService answerSheetService;


    @Autowired
    private QuestionRepository questionRepo;

    @Autowired
    private ResultRepository resultRepo;

    @Autowired
    private ResultService resultService;
    
    @Autowired 
    private UserService userService;

    @Autowired
    private HttpSession session;
    


    // ✅ Load Student Dashboard with Unattempted Exams + Results
    




    // ✅ Start Exam
    @GetMapping("/exams/{id}/start")
    public String startExam(@PathVariable Long id, Model model,
                            @AuthenticationPrincipal CustomUserDetails userDetails) {

        User user = userService.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Exam exam = examService.getExamById(id);

        // 🚫 If already submitted, block access
        if (resultService.existsByUserAndExam(user, exam)) {
            return "redirect:/student/dashboard?error=already-submitted";
        }

        // ✅ Check session if exam already started
        if (session.getAttribute("examStarted-" + id) != null) {
            return "redirect:/student/exams/" + id + "/force-submit";
        }

        // ✅ Set flag to prevent multiple attempts
        session.setAttribute("examStarted-" + id, true);

        List<Question> questions = questionRepo.findByExamId(id);
        List<String> options = List.of("A", "B", "C", "D");

        model.addAttribute("exam", exam);
        model.addAttribute("questions", questions);
        model.addAttribute("options", options);

        return "start-exam";
    }



    // ✅ Submit Exam
    @PostMapping("/exams/{id}/submit")
    public String submitExam(
            @PathVariable Long id,
            @RequestParam MultiValueMap<String, String> formData,
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        Exam exam = examService.getExamById(id);
        List<Question> questions = questionRepo.findByExamId(id);

        int score = 0;

        // ✅ Get fresh user from DB (managed entity)
        String email = userDetails.getUser().getEmail();
        User freshUser = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            String selected = formData.getFirst("q" + i);
            boolean isCorrect = selected != null && selected.equalsIgnoreCase(q.getCorrectAnswer());
            if (isCorrect) score++;

            // ✅ Save the answer for each question
            Answer answer = new Answer();
            answer.setUser(freshUser);
            answer.setExam(exam);
            answer.setQuestion(q);
            answer.setSelectedOption(selected);
            answer.setCorrect(isCorrect);
            answerRepository.save(answer);
        }

        // ✅ Save result only if not already saved
        if (!resultService.existsByUserAndExam(freshUser, exam)) {
            resultService.saveResult(freshUser, exam, score);
        }

        // ✅ Replace the authentication in the session context
        CustomUserDetails updatedUserDetails = new CustomUserDetails(freshUser);
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(
                        updatedUserDetails,
                        updatedUserDetails.getPassword(),
                        updatedUserDetails.getAuthorities()
                );

        SecurityContextHolder.getContext().setAuthentication(authenticationToken);

        // ✅ Redirect back to dashboard
        return "redirect:/dashboard?submitted=true";
    }

    @GetMapping("/exams/{id}/force-submit")
    public String forceSubmitOnBack(@PathVariable Long id,
                                    @AuthenticationPrincipal CustomUserDetails userDetails) {
        User user = userService.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Exam exam = examService.getExamById(id);

        if (!resultService.existsByUserAndExam(user, exam)) {
            resultService.saveResult(user, exam, 0); // auto-submit with 0 score
        }

        session.removeAttribute("examStarted-" + id);

        return "redirect:/dashboard?submitted=true&backexit=true";
    }
    
    @GetMapping("/profile")
    public String showProfile(Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        User user = userDetails.getUser();
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam String email,
                                @RequestParam(required = false) String password,
                                @AuthenticationPrincipal CustomUserDetails userDetails,
                                Model model) {

        User user = userDetails.getUser();

        // ✅ Email update
        if (!email.equalsIgnoreCase(user.getEmail())) {
            user.setEmail(email);
        }

        // ✅ Password update (only if entered)
        if (password != null && !password.isBlank()) {
            user.setPassword(passwordEncoder.encode(password)); // Inject PasswordEncoder
        }

        userRepository.save(user);
        model.addAttribute("user", user);
        model.addAttribute("updateSuccess", true);

        return "profile";
    }
    @PostMapping("/notifications/mark-all-read")
    public String markAllNotificationsAsRead(@AuthenticationPrincipal CustomUserDetails userDetails) {
        User user = userDetails.getUser();

        user.setLastDashboardVisit(LocalDateTime.now());
        userRepository.save(user);

        // ✅ Refresh session with updated user
        CustomUserDetails updatedDetails = new CustomUserDetails(user);
        UsernamePasswordAuthenticationToken newAuth = new UsernamePasswordAuthenticationToken(
                updatedDetails,
                updatedDetails.getPassword(),
                updatedDetails.getAuthorities()
        );
        SecurityContextHolder.getContext().setAuthentication(newAuth);

        return "redirect:/dashboard";
    }
    @GetMapping("/set-course")
    public String showCourseForm(Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        model.addAttribute("user", userDetails.getUser());
        return "set-course";
    }

    @PostMapping("/set-course")
    public String saveCourseInfo(@RequestParam String course,
                                 @RequestParam String year,
                                 @AuthenticationPrincipal CustomUserDetails userDetails) {
        User user = userDetails.getUser();
        user.setCourse(course);
        user.setYear(year);
        userRepository.save(user);
        return "redirect:/dashboard";
    }
    @GetMapping("/answersheet/{examId}")
    public String viewAnswerSheet(@PathVariable Long examId, Model model, Principal principal) {
        String email = principal.getName();
        AnswerSheetDTO answerSheet = answerSheetService.getAnswerSheetForStudent(examId, email);

        model.addAttribute("answerSheet", answerSheet);
        return "view-answersheet"; // HTML template name
    }






    








}
