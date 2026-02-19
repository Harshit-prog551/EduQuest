package com.Harshit.EduQuest.controller;

import com.Harshit.EduQuest.model.question;
import com.Harshit.EduQuest.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {


    @Autowired
    private QuestionService questionService;


    @GetMapping("allQuestions")
    public ResponseEntity<List<question>> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<question>> getQuestionByCategory(@PathVariable String category) {
        return questionService.getQuestionByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody question question) {
        return questionService.addQuestion(question);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Integer id) {
        return questionService.deleteQuestionById(id);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<question> updateQuestion(@PathVariable Integer id, @RequestBody question qs) {
        return questionService.updateQuestion(id, qs);
    }
}
