package com.example.demo.exam;

import com.example.demo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.question.QuestionRepository;
import com.example.demo.answersheet.AnswerRepository;
import com.example.demo.question.Question;

import java.util.List;

@Service
@Transactional
public class ExamService {

    @Autowired
    private ExamRepository examRepository;
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Autowired
    private AnswerRepository answerRepository;

    
    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    
    public Exam saveExam(Exam exam) {
        return examRepository.save(exam);
    }
    
    public List<Exam> getPublishedExamsForCourseAndYear(String course, String year) {
        return examRepository.findByPublishedTrueAndCourseAndYear(course, year);
    }
    


    
    public Exam getExamById(Long id) {
        return examRepository.findById(id).orElse(null);
    }

    
    public List<Exam> getPublishedExams() {
        return examRepository.findByPublishedTrue();
    }

    
    public boolean publishExam(Long id) {
        Exam exam = examRepository.findById(id).orElse(null);
        if (exam != null) {
            exam.setPublished(true);
            examRepository.save(exam);
            return true;
        }
        return false;
    }

    
    public void deleteExam(Long examId) {
        Exam exam = examRepository.findById(examId)
            .orElseThrow(() -> new RuntimeException("Exam not found"));

        // Delete all answers linked to questions in this exam
        List<Question> questions = questionRepository.findByExam(exam);
        for (Question q : questions) {
            answerRepository.deleteByQuestion(q); // You'll write this custom method
        }

        // Then delete questions
        questionRepository.deleteAll(questions);

        // Finally delete the exam
        examRepository.delete(exam);
    }


    
    public List<Exam> getExamsForUser(User user) {
        return examRepository.findByPublishedTrue();
    }
}
