package com.example.demo.result;

import com.example.demo.User;
import com.example.demo.exam.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findByUser(User user);
    Optional<Result> findByUserAndExam(User user, Exam exam);

    // ✅ Custom query to fetch exam and questions eagerly
    @Query("SELECT r FROM Result r JOIN FETCH r.exam e JOIN FETCH e.questions WHERE r.user.id = :userId")
    List<Result> findWithExamByUser(@Param("userId") Long userId);

    
    List<Result> findByExam(Exam exam);

}
