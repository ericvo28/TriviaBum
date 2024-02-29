package coms309.TriviaBum.Questions;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController

public class PutInOrderController {

    @Autowired
    PutInOrderRepository PIOrepo;
    private final String success = "{\"message\":\"success\"}";
    private final String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/putinorderquestions")
    List<PutInOrder> getAllQuestions(){
        return PIOrepo.findAll();
    }

    @GetMapping(path = "/putinorderquestion/{id}")
    Optional<PutInOrder> findById(@PathVariable int id){

        return PIOrepo.findById((long) id);
    }

    @GetMapping(path = "/putinorderquestion/{question}")
    Object getPutInOrderId(@PathVariable String question){
        for(int i = 0; i < PIOrepo.count(); i++) {
            PutInOrder temp = PIOrepo.getReferenceById((long)i);
            if (Objects.equals(temp.question, question)) {
                return temp.getId();
            }
        }
        return "Question not found, unable to return ID";
    }

    @DeleteMapping(path = "/putinorderquestion/{id}")
    String deletePutInOrder(@PathVariable Long id){
        PIOrepo.deleteById(id);
        return success;
    }

    //method to create from path variables
    @PostMapping(path = "/putinorderquestion/create/{question}/{correct}/{inc1}/{inc2}/{inc3}")
    String createPutInOrder(@PathVariable String correct, @PathVariable String inc1,@PathVariable String inc2,
                                @PathVariable String inc3,@PathVariable String question){
        if (correct == null | inc1 == null | inc2 == null | inc3 == null | question == null){
            return failure;
        }
        PutInOrder PutInOrder = new PutInOrder(correct, inc1, inc2, inc3, question);
        PIOrepo.save(PutInOrder);
        return success;
    }

    //method to create using Requestbodies
    @PostMapping(path = "/putinorderquestion/create")
    String createPutInOrderRB(@RequestBody String correct, @RequestBody String inc1,@RequestBody String inc2,
                                  @RequestBody String inc3,@RequestBody String question){
        PutInOrder PutInOrder = new PutInOrder(correct, inc1, inc2, inc3, question);
        PIOrepo.save(PutInOrder);
        return success;
    }




    @PutMapping(path = "putinorderquestion/{id}")
    String editPutInOrder(@RequestBody String answer1, @RequestBody String answer2, @RequestBody String answer3,
                              @RequestBody String answer4, @RequestBody String question, @PathVariable int id){
        try {
            PutInOrder old = PIOrepo.getReferenceById((long)id);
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
            PIOrepo.save(old);
        }catch(Exception e){
            return failure;
        }


        return success;
    }





}