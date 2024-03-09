package coms309.TriviaBum.Questions;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import coms309.TriviaBum.Helpers.Q4RequestParser;
import coms309.TriviaBum.Users.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class TrueFalseQuestionController {
    @Autowired
    TrueFalseQuestionRepository TrueFalseRepository;
    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/truefalsequestions")
    List<TrueFalse> getAllQuestions(){
        return TrueFalseRepository.findAll();
    }


    //method to get truefalse question from ID tag
    @GetMapping(path = "/truefalsequestion/{id}")
    TrueFalse findById(@PathVariable int id){
        return TrueFalseRepository.findById(id);
    }

    //method to get TrueFalse question object from "question" string
    @PostMapping(path = "/multiplechoicequestion/create")
    String createMultipleChoiceRB(@RequestBody String question){
        Q4RequestParser temp = new Q4RequestParser(question);
        TrueFalse truefalse = new TrueFalse(temp.getAnswer1(), temp.getAnswer2(), temp.getQuestion());
        TrueFalseRepository.save(truefalse);
        return success;
    }

    //method to create from path variables
    @PostMapping(path = "truefalse/post/{correctans}/{incorrectansw}/{question}")
    TrueFalse PostUserByPath(@PathVariable String correctans, @PathVariable String incorrectansw, @PathVariable String question){
        TrueFalse trueFalse = new TrueFalse(correctans, incorrectansw, question);
        return TrueFalseRepository.save(trueFalse);
    }

    

    //method to delete true false question by using its ID tag
    @DeleteMapping(path = "/truefalse/{id}")
    String deleteTrueFalse(@PathVariable int id){
        TrueFalseRepository.deleteById(id);
        return success;
    }


//method to update truefalse question
    @PutMapping(path = "truefalse/{id}")
    String editMultipleChoice(@RequestBody String correct, @RequestBody String incorrect, @RequestBody String question, @PathVariable int id){
        try {
            TrueFalse old = TrueFalseRepository.findById(id);
            old.setCorrectAnswer(correct);
            old.setIncorrectAnswer(incorrect);
            old.setQuestion(question);
            TrueFalseRepository.save(old);
        }catch(Exception e){
            return failure;
        }
        return success;
    }

}
