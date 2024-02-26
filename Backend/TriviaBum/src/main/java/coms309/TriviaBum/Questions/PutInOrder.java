package coms309.TriviaBum.Questions;

import coms309.TriviaBum.Questions.Question;

public class PutInOrder extends Question {

    QuestionType questionType;

    //answer 1 will be the answer that should be 1st in the answer order
    //answer 4 should be the answer that is selected last (least correct)
    String answer1;
    String answer2;
    String answer3;
    String answer4;


    PutInOrder(String answer1, String answer2, String answer3, String answer4){
        this.questionType = QuestionType.PUTINORDER;
        this.answer1 = answer1;
        this.answer2 = answer2;
        this.answer3 = answer3;
        this.answer4 = answer4;
    }
}
