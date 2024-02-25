package coms309.TriviaBum.Questions;

import coms309.TriviaBum.Questions.Question;

public class PutInOrder extends Question {

    //answer 1 will be the answer that should be 1st in the answer order
    //answer 4 should be the answer that is selected last (least correct)
    QuestionType questionType;
    String correctAnswer;
    String answer2;
    String answer3;
    String answer4;


    PutInOrder(String answer1, String answer2, String answer3, String answer4){
        super(answer1, answer2, answer3, answer4, QuestionType.MULTIPLECHOICE);

    }
}
