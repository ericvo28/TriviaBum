package coms309.TriviaBum.Questions;

import java.util.List;
import java.util.Optional;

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

    @PostMapping(path = "truefalse/post/{correctans}/{incorrectansw}/{question}")
    TrueFalse PostUserByPath(@PathVariable String correctans, @PathVariable String incorrectansw, @PathVariable String question){
        TrueFalse trueFalse = new TrueFalse(correctans, incorrectansw, question);
        return TrueFalseRepository.save(trueFalse);
    }

    @GetMapping(path = "/{question}")
    TrueFalse GetUserByPath(@PathVariable String question){
        List<TrueFalse> trueFalseList = TrueFalseRepository.findAll();
        for(int i = 0; i < trueFalseList.size(); i++){
            if(trueFalseList.get(i).getQuestion().equals(question)){
                return trueFalseList.get(i);
            }
        }
        return null;
    }

//    @PutMapping("users/{id}")
//    TrueFalse updateTrueFalse(@PathVariable int id, @RequestBody TrueFalse request){
//        if(TrueFalseRepository.findById(id) == null){
//            return null;
//        }
//        TrueFalseRepository.save(request);
//        return TrueFalseRepository.findById(id);
//    }

}
