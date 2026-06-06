package com.example.demo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.demo.exam.Exam;
import com.example.demo.exam.ExamService;
import com.example.demo.material.Material;
import com.example.demo.material.MaterialService;
import com.example.demo.notification.NotificationDTO;
import com.example.demo.result.Result;
import com.example.demo.result.ResultService;
import com.example.demo.result.ResultViewDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private ExamService examService;

    @Autowired
    private MaterialService materialService;

    @Autowired
    private ResultService resultService;

    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public String studentDashboard(Model model, @AuthenticationPrincipal CustomUserDetails userDetails) {
        User user = userDetails.getUser();

        // 🔐 Ask to set course/year if missing
        if (user.getCourse() == null || user.getCourse().isBlank() ||
            user.getYear() == null || user.getYear().isBlank()) {
            return "redirect:/student/set-course";
        }

        String course = user.getCourse();
        String year = user.getYear();

        LocalDateTime lastVisit = user.getLastDashboardVisit();

        // ✅ Only fetch exams that match student's course/year
        List<Exam> allExams = examService.getPublishedExamsForCourseAndYear(course, year);

        // ✅ Filter exams that this user has not yet attempted
        List<Result> results = resultService.getResultsForUser(user);
        List<Exam> unattemptedExams = allExams.stream()
                .filter(exam -> results.stream().noneMatch(r -> r.getExam().getId().equals(exam.getId())))
                .toList();

        // ✅ Map results to DTOs for view
        List<ResultViewDTO> resultDTOs = results.stream()
                .map(r -> {
                    Exam exam = r.getExam();
                    String title = exam.getTitle();
                    int totalQuestions = exam.getQuestions() != null ? exam.getQuestions().size() : 0;
                    return new ResultViewDTO(exam.getId(), title, r.getScore(), totalQuestions);

                })
                .toList();

        // ✅ Only fetch study materials that match student's course/year
        List<Material> materials = materialService.getMaterialsForStudent(course, year);

        // ✅ Prepare notifications (new exams/materials since last visit)
        List<NotificationDTO> notifications = new ArrayList<>();

        for (Exam exam : unattemptedExams) {
            if (lastVisit == null || (exam.getCreatedAt() != null && exam.getCreatedAt().isAfter(lastVisit))) {
                notifications.add(new NotificationDTO("📢 New exam scheduled: " + exam.getTitle(), "EXAM"));
            }
        }

        for (Material mat : materials) {
            if (lastVisit == null || (mat.getUploadedAt() != null && mat.getUploadedAt().isAfter(lastVisit))) {
                notifications.add(new NotificationDTO("📘 New material uploaded: " + mat.getTitle(), "MATERIAL"));
            }
        }

        // ✅ Add everything to model
        model.addAttribute("exams", unattemptedExams);
        model.addAttribute("resultDTOs", resultDTOs);
        model.addAttribute("materials", materials);
        model.addAttribute("notifications", notifications);
        model.addAttribute("user", user);

        // ✅ Logging (optional for debugging)
        System.out.println("✅ Dashboard Rendered:");
        System.out.println("👤 User: " + user.getEmail());
        System.out.println("📝 Exams Available: " + unattemptedExams.size());
        System.out.println("📊 Results Count: " + resultDTOs.size());
        System.out.println("📚 Materials Count: " + materials.size());
        System.out.println("🔔 Notifications Count: " + notifications.size());
        System.out.println("📅 Last Dashboard Visit: " + user.getLastDashboardVisit());

        return "dashboard";
    }
}
