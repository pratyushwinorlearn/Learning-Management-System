package com.example.demo.result;

public class ResultViewDTO {
    private Long examId;
    private String examTitle;
    private int score;
    private int totalQuestions;

    public ResultViewDTO(Long examId, String examTitle, int score, int totalQuestions) {
        this.examId = examId;
        this.examTitle = examTitle;
        this.score = score;
        this.totalQuestions = totalQuestions;
    }

    public Long getExamId() {
        return examId;
    }

    public String getExamTitle() {
        return examTitle;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }
}
