package com.example.demo.exam;

import com.example.demo.question.Question;
import com.fasterxml.jackson.annotation.*;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "exam")
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
 // In Exam.java
    @Column(name = "created_at")
    private LocalDateTime createdAt;


    @NotBlank(message = "Exam title is required")
    @Column(nullable = false, length = 100)
    private String title;
    
    @Column(nullable = true)
    private String course;

    @Column(nullable = true)
    private String year;

    @NotBlank(message = "Subject is required")
    @Column(nullable = false, length = 50)
    private String subject;

    @NotNull(message = "Date is required")
    @FutureOrPresent(message = "Date must be in the present or future")
    @Column(columnDefinition = "DATE", nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Integer durationInMinutes = 60;  // Default to 60 minutes// ✅ New field

    @Column(nullable = false)
    private boolean published = false;
    
    


    @OneToMany(mappedBy = "exam", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Question> questions;

    // Constructors
    public Exam() {
    }

    public Exam(String title, String subject, LocalDate date, Integer durationInMinutes) {
        this.title = title;
        this.subject = subject;
        this.date = date;
        this.durationInMinutes = durationInMinutes;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getTitle() {
        return title;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Integer getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(Integer durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public boolean isPublished() {
        return published;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }

    public void addQuestion(Question question) {
        questions.add(question);
        question.setExam(this);
    }

    public void removeQuestion(Question question) {
        questions.remove(question);
        question.setExam(null);
    }

    @Override
    public String toString() {
        return "Exam{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", subject='" + subject + '\'' +
                ", date=" + date +
                ", durationInMinutes=" + durationInMinutes +
                ", published=" + published +
                '}';
    }
}
