package com.example.demo.result;

import com.example.demo.User;
import com.example.demo.exam.Exam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {

    @Autowired
    private ResultRepository resultRepo;

    public List<Result> getResultsForUser(User user) {
        List<Result> results = resultRepo.findWithExamByUser(user.getId());
        System.out.println("▶️ Fetched " + results.size() + " result(s) for user ID: " + user.getId());
        for (Result r : results) {
            System.out.println("📘 Exam: " + r.getExam().getTitle() + ", Score: " + r.getScore());
        }
        return results;
    }


    public boolean existsByUserAndExam(User user, Exam exam) {
        return resultRepo.findByUserAndExam(user, exam).isPresent();
    }

    public void saveResult(User user, Exam exam, int score) {
        System.out.println("✅ Saving result for user: " + user.getId() + ", exam: " + exam.getId());

        Result result = new Result();
        result.setUser(user);
        result.setExam(exam);
        result.setScore(score);
        resultRepo.saveAndFlush(result);
    }


}
