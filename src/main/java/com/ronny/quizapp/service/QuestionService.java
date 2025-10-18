package com.ronny.quizapp.service;

import com.ronny.quizapp.dao.QuestionDao;
import com.ronny.quizapp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions(){
        try{
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            //throw new RuntimeException(e);
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

   public ResponseEntity<List<Question>> findByCategory(String categoryName){
        try {
            return new ResponseEntity<>(questionDao.findByCategory(categoryName), HttpStatus.OK);
        } catch (Exception e) {
            //throw new RuntimeException(e);
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
   }

   public ResponseEntity<String> addQuestion(Question question){
        try {
            questionDao.save(question);
            return new ResponseEntity("success", HttpStatus.CREATED);
        } catch (Exception e) {
            //throw new RuntimeException(e);
            e.printStackTrace();
        }
       return new ResponseEntity<>("", HttpStatus.BAD_REQUEST);
   }
}
