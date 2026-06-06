package com.example.demo.result;

import com.example.demo.User;
import com.example.demo.exam.Exam;
import jakarta.persistence.*;

@Entity
@Table(name = "result")
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER) // 👈 EAGER to fetch full exam
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    private Exam exam;
    
    

    private int score;

    public Result() {}

    public Result(User user, Exam exam, int score) {
        this.user = user;
        this.exam = exam;
        this.score = score;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Exam getExam() { return exam; }
    public void setExam(Exam exam) { this.exam = exam; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
}
