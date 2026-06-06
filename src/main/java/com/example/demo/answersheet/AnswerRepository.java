package com.example.demo.answersheet;

import com.example.demo.exam.Exam;
import com.example.demo.question.Question;
import com.example.demo.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    List<Answer> findByUserAndExam(User user, Exam exam);

    List<Answer> findByExam(Exam exam);

    List<Answer> findByUser(User user);
    
    void deleteByQuestion(Question question);



}
