package coms309.TriviaBum.Questions;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class MultipleChoiceQuestionController {
    @Autowired
    MultipleChoiceQuestionRepository MCquestionRepository;
    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/multiplechoicequestions")
    List<MultipleChoice> getAllQuestions(){
        return MCquestionRepository.findAll();
    }

    @GetMapping(path = "/multiplechoicequestion/{id}")
    MultipleChoice findById(@PathVariable int id){
        return MCquestionRepository.findById(id);
    }

    @GetMapping(path = "/multiplechoicequestion/{question}")
    Object getMultipleChoiceId(@PathVariable String question){
        for(int i = 0; i < MCquestionRepository.count(); i++) {
            MultipleChoice mult = MCquestionRepository.findById(i);
            if (Objects.equals(mult.question, question)) {
                return mult.getId();
            }
        }
        return "ID not found";
    } 

    @DeleteMapping(path = "/multiplechoicequestion/{id}")
    String deleteMultipleChoice(@PathVariable int id){
        MCquestionRepository.deleteById(id);
        return success;
    }

    @PostMapping(path = "/multiplechoicequestion/create/{question}/{correct}/{inc1}/{inc2}/{inc3}")
    String createMultipleChoice(@PathVariable String correct, @PathVariable String inc1,@PathVariable String inc2,
                                @PathVariable String inc3,@PathVariable String question){
        MultipleChoice multipleChoice = new MultipleChoice(correct, inc1, inc2, inc3, question);
        MCquestionRepository.save(multipleChoice);
        return success;
    }

    @PutMapping(path = "multiplechoicequestion/{id}")
    String editMultipleChoice(@RequestBody String correct, @RequestBody String inc1, @RequestBody String inc2,
                              @RequestBody String inc3, @RequestBody String question, @PathVariable int id){
        try {
            MultipleChoice old = MCquestionRepository.findById(id);
            old.setAnswer1(correct);
            old.setAnswer2(inc1);
            old.setAnswer3(inc2);
            old.setAnswer4(inc3);
            old.setQuestion(question);
            MCquestionRepository.save(old);
        }catch(Exception e){
            return failure;
        }


        return success;
    }


//    @PostMapping(path = "/phones")
//    String createPhone(Question question){
//        if (question == null)
//            return failure;
//        MCquestionRepository.save(question);
//        return success;
//    }


}
