package com.example.demo.question;

import com.example.demo.exam.Exam;
import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import com.example.demo.answersheet.Answer;

@Entity
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Question text cannot be blank")
    @Size(max = 1000, message = "Question text cannot exceed 1000 characters")
    @Column(nullable = false, length = 1000)
    private String questionText;
    
    @Column(length = 1000)
    private String content;


    @NotBlank(message = "Option A cannot be blank")
    @Column(name = "option_a", nullable = false)
    private String optionA;

    @NotBlank(message = "Option B cannot be blank")
    @Column(name = "option_b", nullable = false)
    private String optionB;

    @NotBlank(message = "Option C cannot be blank")
    @Column(name = "option_c", nullable = false)
    private String optionC;

    @NotBlank(message = "Option D cannot be blank")
    @Column(name = "option_d", nullable = false)
    private String optionD;

    @NotBlank(message = "Correct answer must be specified")
    @Column(nullable = false)
    private String correctAnswer;

    @NotNull(message = "Exam must be specified")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    @JsonBackReference
    private Exam exam;
    
    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Answer> answers;



    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    public String getOptionA() { return optionA; }
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setOptionA(String optionA) { this.optionA = optionA; }
    public String getOptionB() { return optionB; }
    public void setOptionB(String optionB) { this.optionB = optionB; }
    public String getOptionC() { return optionC; }
    public void setOptionC(String optionC) { this.optionC = optionC; }
    public String getOptionD() { return optionD; }
    public void setOptionD(String optionD) { this.optionD = optionD; }
    public String getCorrectAnswer() { return correctAnswer; }
    public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer; }
    public Exam getExam() { return exam; }
    public void setExam(Exam exam) { this.exam = exam; }
}