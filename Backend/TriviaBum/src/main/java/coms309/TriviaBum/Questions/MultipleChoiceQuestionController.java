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
    Optional<MultipleChoice> findById(@PathVariable Long id){
        return MCquestionRepository.findById(id);
    }

//    @GetMapping(path = "/multiplechoicequestion/{question}")
//    Object getMultipleChoiceId(@PathVariable String question){
//        for(int i = 0; i < MCquestionRepository.count(); i++) {
//            MultipleChoice mult = MCquestionRepository.findById(i);
//            if (Objects.equals(mult.question, question)) {
//                return mult.getId();
//            }
//        }
//        return "Question not found, unable to return ID";
//    }

    @DeleteMapping(path = "/multiplechoicequestion/delete/{id}")
    String deleteMultipleChoice(@PathVariable Long id){

        MCquestionRepository.deleteById(id);
        return success;
    }

    //method to create using Requestbodies
    @PostMapping(path = "/multiplechoicequestion/create")
    String createMultipleChoice(@RequestParam String correct, @RequestParam String inc1,@RequestParam String inc2,
                                @RequestParam String inc3,@RequestParam String question){
        MultipleChoice multipleChoice = new MultipleChoice(correct, inc1, inc2, inc3, question);
        MCquestionRepository.save(multipleChoice);
        return success;
    }

//    @PutMapping(path = "multiplechoicequestion/{id}")
//    String editMultipleChoice(@RequestBody String answer1, @RequestBody String answer2, @RequestBody String answer3,
//                              @RequestBody String answer4, @RequestBody String question, @PathVariable Long id){
//        try {
//            MultipleChoice old = MCquestionRepository.findById(id);
//            old.setAnswer1(answer1);
//            old.setAnswer2(answer2);
//            old.setAnswer3(answer3);
//            old.setAnswer4(answer4);
//            old.setQuestion(question);
//            MCquestionRepository.save(old);
//        }catch(Exception e){
//            return failure;
//        }
//
//
//        return success;
//    }


//    @PostMapping(path = "/phones")
//    String createPhone(Question question){
//        if (question == null)
//            return failure;
//        MCquestionRepository.save(question);
//        return success;
//    }


}
