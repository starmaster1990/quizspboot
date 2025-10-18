package com.ronny.quizapp.service;

import com.ronny.quizapp.dao.QuestionDao;
import com.ronny.quizapp.dao.QuizDao;
import com.ronny.quizapp.model.Question;
import com.ronny.quizapp.model.QuestionWrapper;
import com.ronny.quizapp.model.Quiz;
import com.ronny.quizapp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<String> create(String category, int numQ, String title) {
        List<Question> questions = questionDao.findRandomQuestionsByCategory(category, numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizDao.save(quiz);

        return new ResponseEntity<>("ok",HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> get(int quizId){
        Quiz quiz = quizDao.findById(quizId).orElse(new Quiz());
        List<Question> questionsFromDB = quiz.getQuestions();
        List<QuestionWrapper> questionsForUser = new ArrayList<>();

        for(Question q : questionsFromDB){
            questionsForUser.add(new QuestionWrapper(
                q.getId(),
                q.getQuestionTitle(),
                q.getOption1(),
                q.getOption2(),
                q.getOption3(),
                q.getOption4()
            ));
        }


        return new ResponseEntity<>(questionsForUser,HttpStatus.OK);
    }

    public ResponseEntity<Integer>calculateResult(int id, List<Response> responses){
        Quiz quiz = quizDao.findById(id).get();
        List<Question> questions = quiz.getQuestions();

        int right = 0;
        int i = 0;

        for(Response response : responses){
                if(response.getResponse().equals(questions.get(i).getRightAnswer()))
                    right++;

                i++;
        }

        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
