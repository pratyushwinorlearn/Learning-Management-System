package com.example.demo.exam;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, Long> {
    List<Exam> findByPublishedTrue();
    List<Exam> findByPublishedTrueAndCourseAndYear(String course, String year);
    Optional<Exam> findByTitle(String title);


}
