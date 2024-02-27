package coms309.TriviaBum.Questions;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MultipleChoiceQuestionController {
    @Autowired
    MultipleChoiceQuestionRepository MCquestionRepository;
    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/MultipleChoiceQuestions")
    List<MultipleChoice> getAllQuestions(){
        return MCquestionRepository.findAll();
    }

//    @GetMapping(path = "/questions/{id}")
//    Question getQuestionById( @PathVariable int id){
//        return MCquestionRepository.findById(id);
//    }

//    @PostMapping(path = "/phones")
//    String createPhone(Question question){
//        if (question == null)
//            return failure;
//        MCquestionRepository.save(question);
//        return success;
//    }


}
