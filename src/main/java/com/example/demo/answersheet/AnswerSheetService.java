package com.example.demo.answersheet;

import com.example.demo.exam.Exam;
import com.example.demo.exam.ExamRepository;
import com.example.demo.question.Question;
import com.example.demo.User;
import com.example.demo.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnswerSheetService {

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Method 1: When you have examId and userId
    public AnswerSheetDTO getAnswerSheet(Long userId, Long examId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        List<Answer> answers = answerRepository.findByUserAndExam(user, exam);

        List<QuestionAnswerDTO> questionDTOs = answers.stream().map(answer -> {
            Question question = answer.getQuestion();
            return new QuestionAnswerDTO(
                    question.getQuestionText(),
                    question.getOptionA(),
                    question.getOptionB(),
                    question.getOptionC(),
                    question.getOptionD(),
                    question.getCorrectAnswer(),
                    answer.getSelectedOption()
            );
        }).collect(Collectors.toList());

        int totalMarks = questionDTOs.size();
        int score = (int) answers.stream().filter(Answer::isCorrect).count();

        return new AnswerSheetDTO(exam.getTitle(), score, totalMarks, questionDTOs);
    }

    // ✅ Method 2: When you have examTitle and studentId (required by your controller)
    public AnswerSheetDTO getAnswerSheetForStudent(Long examId, String studentEmail) {
        User user = userRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + studentEmail));

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found with ID: " + examId));

        List<Answer> answers = answerRepository.findByUserAndExam(user, exam);

        List<QuestionAnswerDTO> questionDTOs = answers.stream().map(answer -> {
            Question question = answer.getQuestion();
            return new QuestionAnswerDTO(
                    question.getQuestionText(),
                    question.getOptionA(),
                    question.getOptionB(),
                    question.getOptionC(),
                    question.getOptionD(),
                    question.getCorrectAnswer(),
                    answer.getSelectedOption()
            );
        }).collect(Collectors.toList());

        int totalMarks = questionDTOs.size();
        int score = (int) answers.stream().filter(Answer::isCorrect).count();

        return new AnswerSheetDTO(exam.getTitle(), score, totalMarks, questionDTOs);
    }

}
