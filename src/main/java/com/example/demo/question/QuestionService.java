package com.example.demo.question;

import com.example.demo.exam.Exam;
import com.example.demo.exam.ExamRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final ExamRepository examRepository;

    @Autowired
    public QuestionService(QuestionRepository questionRepository, ExamRepository examRepository) {
        this.questionRepository = questionRepository;
        this.examRepository = examRepository;
    }

    public Question addQuestion(QuestionDTO dto) {
        Exam exam = examRepository.findById(dto.getExamId())
                .orElseThrow(() -> new IllegalArgumentException("Exam not found with id: " + dto.getExamId()));

        Question question = new Question();
        question.setQuestionText(dto.getQuestionText());
        question.setOptionA(dto.getOptionA());
        question.setOptionB(dto.getOptionB());
        question.setOptionC(dto.getOptionC());
        question.setOptionD(dto.getOptionD());
        question.setCorrectAnswer(dto.getCorrectAnswer());
        question.setExam(exam);

        return questionRepository.save(question);
    }

    public List<Question> getQuestionsByExamId(Long examId) {
        return questionRepository.findByExamId(examId);
    }

    public Question updateQuestion(Long id, Question updatedQuestion) {
        return questionRepository.findById(id)
                .map(question -> {
                    question.setQuestionText(updatedQuestion.getQuestionText());
                    question.setOptionA(updatedQuestion.getOptionA());
                    question.setOptionB(updatedQuestion.getOptionB());
                    question.setOptionC(updatedQuestion.getOptionC());
                    question.setOptionD(updatedQuestion.getOptionD());
                    question.setCorrectAnswer(updatedQuestion.getCorrectAnswer());
                    return questionRepository.save(question);
                })
                .orElseThrow(() -> new IllegalArgumentException("Question not found with id: " + id));
    }

    public void deleteQuestion(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new IllegalArgumentException("Question not found with id: " + id);
        }
        questionRepository.deleteById(id);
    }

    public Optional<Question> getQuestionByIdAndExamId(Long id, Long examId) {
        return questionRepository.findByIdAndExamId(id, examId);
    }
}