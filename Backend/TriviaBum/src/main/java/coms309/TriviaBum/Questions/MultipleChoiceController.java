package coms309.TriviaBum.Questions;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import coms309.TriviaBum.Helpers.Q4RequestParser;
import coms309.TriviaBum.Helpers.Q4RequestParserID;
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
    MultipleChoice findById(@PathVariable Long id){
        return MCquestionRepository.getReferenceById(id);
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
    @PostMapping(path = "/multiplechoicequestion/create/{answer1}/{answer2}/{answer3}/{answer4}/{question}")
    String createMultipleChoice(@PathVariable String answer1, @PathVariable String answer2,@PathVariable String answer3,
                                @PathVariable String answer4,@PathVariable String question){
        if (answer1 == null | answer2 == null | answer3 == null | answer4 == null | question == null){
            return failure;
        }
        MultipleChoice multipleChoice = new MultipleChoice(answer1, answer2, answer3, answer4, question);
        MCquestionRepository.save(multipleChoice);
        return success;
    }

    //method to create using Requestbodies
    @PostMapping(path = "/multiplechoicequestion/create")
    String createMultipleChoiceRB(@RequestBody String question){
        Q4RequestParser temp = new Q4RequestParser(question);
        MultipleChoice multipleChoice = new MultipleChoice(temp.getAnswer1(), temp.getAnswer2(), temp.getAnswer3(),
                temp.getAnswer4(), temp.getQuestion());
        MCquestionRepository.save(multipleChoice);
        return success;
    }




    @PutMapping(path = "multiplechoicequestion/edit")
    String editMultipleChoice(@RequestBody String question){
        try {
            Q4RequestParserID temp = new Q4RequestParserID(question);
            MultipleChoice old = MCquestionRepository.getReferenceById((long)temp.getID());
            if(temp.getAnswer1() != null){
                old.setAnswer1(temp.getAnswer1());
            }
            if(!(temp.getAnswer2().isEmpty())){
                old.setAnswer2(temp.getAnswer2());

            }
            if(!(temp.getAnswer3().isEmpty())){
                old.setAnswer3(temp.getAnswer4());

            }
            if(!(temp.getAnswer4().isEmpty())){
                old.setAnswer4(temp.getAnswer4());

            }
            if(!(temp.getQuestion().isEmpty())) {
                old.setQuestion(temp.getQuestion());
            }
            MCquestionRepository.save(old);
        }catch(Exception e){
            return failure;
        }


        return success;
    }





}
