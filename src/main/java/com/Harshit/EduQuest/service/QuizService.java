package com.Harshit.EduQuest.service;


import com.Harshit.EduQuest.DAO.QuizDao;
import com.Harshit.EduQuest.DAO.questionDao;
import com.Harshit.EduQuest.model.Quiz;
import com.Harshit.EduQuest.model.question;
import com.Harshit.EduQuest.model.questionWrapper;
import com.Harshit.EduQuest.model.response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuizDao quizDao;

    @Autowired
    private questionDao questionDao;


    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<question> questions = questionDao.findRandomQuestionByCategory(category,numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);

        return new ResponseEntity<>("success", HttpStatus.CREATED);

    }

    public ResponseEntity<List<questionWrapper>> getQuizQuestions(Integer id) {
        Quiz quiz = quizDao.findById(id).orElseThrow(() -> //find quiz by ID
                new RuntimeException("Quiz not found"));

        List<question> questionsDB = quiz.getQuestions(); //fetching all questions from DB
        List<questionWrapper> questionsForUser = new ArrayList<>();

        for (question q : questionsDB) {
            questionsForUser.add(new questionWrapper(q.getId(), q.getQuestionTitle(),
                    q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4()));
        }

        return new ResponseEntity<>(questionsForUser, HttpStatus.OK);

    }

    public ResponseEntity<Integer> submitQuiz(Integer id, List<response> responses) {
        Quiz quiz = quizDao.findById(id).get();
        List<question> questions = quiz.getQuestions();

        int right = 0;
        int i = 0;
        for(response r : responses) {
            if(r.getResponse().equals(questions.get(i).getRightAnswer())){
                right++;
            }
            i++;
        }
        return new  ResponseEntity<>(right, HttpStatus.OK);
    }
}
