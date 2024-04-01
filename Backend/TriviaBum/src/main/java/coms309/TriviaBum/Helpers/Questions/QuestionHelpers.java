package coms309.TriviaBum.Helpers.Questions;

import coms309.TriviaBum.Questions.FillBlank.FillBlank;
import coms309.TriviaBum.Questions.FillBlank.FillBlankRepository;
import coms309.TriviaBum.Questions.MultipleChoice.MultipleChoice;
import coms309.TriviaBum.Questions.MultipleChoice.MultipleChoiceController;
import coms309.TriviaBum.Questions.MultipleChoice.MultipleChoiceRepository;
import coms309.TriviaBum.Questions.PutInOrder.PutInOrder;
import coms309.TriviaBum.Questions.PutInOrder.PutInOrderRepository;
import coms309.TriviaBum.Questions.Select.SelectQ;
import coms309.TriviaBum.Questions.Select.SelectRepository;
import coms309.TriviaBum.Questions.TrueFalse.TrueFalse;
import coms309.TriviaBum.Questions.TrueFalse.TrueFalseRepository;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Random;

public class QuestionHelpers {
    FillBlankRepository fill;
    MultipleChoiceRepository mult;
    PutInOrderRepository put;
    SelectRepository select;
    TrueFalseRepository truefalse;
    @GetMapping(path = "/getrandomquestion")
    Object getRandomQuestion(){
        Random random = new Random();
        int qType = random.nextInt(5);
        if (qType == 0){
            List<MultipleChoice> temp = mult.findAll();
            int size = temp.size();
            int randID = random.nextInt(size);
            return mult.findById((long) randID);
        }
        if (qType == 1){
            List<SelectQ> temp = select.findAll();
            int size = temp.size();
            int randID = random.nextInt(size);
            return select.findById((long) randID);
        }
        if (qType == 2){
            List<TrueFalse> temp = truefalse.findAll();
            int size = temp.size();
            int randID = random.nextInt(size);
            return truefalse.findById((long) randID);
        }
        if (qType == 3){

            List<PutInOrder> temp = put.findAll();
            int size = temp.size();
            int randID = random.nextInt(size);
            return put.findById((long) randID);
        }
        else{
            List<FillBlank> temp = fill.findAll();
            int size = temp.size();
            int randID = random.nextInt(size);
            return fill.findById((long) randID);
        }
    }

}
