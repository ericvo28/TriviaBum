package coms309.TriviaBum.Questions;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import coms309.TriviaBum.Users.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class MultipleChoiceController{
    @Autowired
    MultipleChoiceRepository MCquestionRepository;
    private final String success = "{\"message\":\"success\"}";
    private final String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/multiplechoicequestions")
    List<MultipleChoice> getAllQuestions(){
        return MCquestionRepository.findAll();
    }

    @GetMapping(path = "/multiplechoicequestion/{id}")
    Optional<MultipleChoice> findById(@PathVariable Long id){

        return MCquestionRepository.findById(id);
    }

    @GetMapping(path = "multiplechoicequestion/{id}")
    MultipleChoice getMultipleChoice(@PathVariable Long id){
        List<MultipleChoice> MultipleChoicelist = MCquestionRepository.findAll();
        for(int i = 0; i < MultipleChoicelist.size(); i++){
            if(MultipleChoicelist.get(i).getId() == ((id))){
                return MultipleChoicelist.get(i);
            }
        }
        return null;
    }

    @GetMapping(path = "/multiplechoicequestion/{question}")
    Object getMultipleChoiceId(@PathVariable String question){
        for(int i = 0; i < MCquestionRepository.count(); i++) {
            MultipleChoice mult = MCquestionRepository.getReferenceById((long)i);
            if (Objects.equals(mult.question, question)) {
                return mult.getId();
            }
        }
        return "Question not found, unable to return ID";
    }

    @GetMapping(path = "/multiplechoicequestion/getanswer1/{id}")
    String getAnswer1(@PathVariable Long id){
        MultipleChoice temp = MCquestionRepository.getReferenceById(id);
         return temp.answer1;
    }

    @GetMapping(path = "/multiplechoicequestion/getanswer2/{id}")
    String getAnswer2(@PathVariable Long id){
        MultipleChoice temp = MCquestionRepository.getReferenceById(id);
        return temp.answer2;
    }

    @GetMapping(path = "/multiplechoicequestion/getanswer3/{id}")
    String getAnswer3(@PathVariable Long id){
        MultipleChoice temp = MCquestionRepository.getReferenceById(id);
        return temp.answer3;
    }

    @GetMapping(path = "/multiplechoicequestion/getanswer4/{id}")
    String getAnswer4(@PathVariable Long id){
        MultipleChoice temp = MCquestionRepository.getReferenceById(id);
        return temp.answer4;
    }

    @GetMapping(path = "/multiplechoicequestion/getquestion/{id}")
    String getQuestion(@PathVariable Long id){
        MultipleChoice temp = MCquestionRepository.getReferenceById(id);
        return temp.question;
    }

    @DeleteMapping(path = "/multiplechoicequestion/{id}")
    String deleteMultipleChoice(@PathVariable Long id){
        MCquestionRepository.deleteById(id);
        return success;
    }

    //method to create from path variables
    @PostMapping(path = "/multiplechoicequestion/create/{question}/{correct}/{inc1}/{inc2}/{inc3}")
    String createMultipleChoice(@PathVariable String correct, @PathVariable String inc1,@PathVariable String inc2,
                                @PathVariable String inc3,@PathVariable String question){
        if (correct == null | inc1 == null | inc2 == null | inc3 == null | question == null){
            return failure;
        }
        MultipleChoice multipleChoice = new MultipleChoice(correct, inc1, inc2, inc3, question);
        MCquestionRepository.save(multipleChoice);
        return success;
    }

    //method to create using Requestbodies
    @PostMapping(path = "/multiplechoicequestion/create")
    String createMultipleChoiceRB(@RequestBody String correct, @RequestBody String inc1,@RequestBody String inc2,
                                @RequestBody String inc3,@RequestBody String question){
        MultipleChoice multipleChoice = new MultipleChoice(correct, inc1, inc2, inc3, question);
        MCquestionRepository.save(multipleChoice);
        return success;
    }




    @PutMapping(path = "multiplechoicequestion/{id}")
    String editMultipleChoice(@RequestBody String answer1, @RequestBody String answer2, @RequestBody String answer3,
                              @RequestBody String answer4, @RequestBody String question, @PathVariable int id){
        try {
            MultipleChoice old = MCquestionRepository.getReferenceById((long)id);
            if(answer1 != null){
                old.setAnswer1(answer1);
            }
            if(answer2 != null){
                old.setAnswer2(answer2);

            }
            if(answer3 != null){
                old.setAnswer3(answer3);

            }
            if(answer4 != null){
                old.setAnswer4(answer4);

            }
            if(question != null) {
                old.setQuestion(question);
            }
            MCquestionRepository.save(old);
        }catch(Exception e){
            return failure;
        }


        return success;
    }





}
