package coms309.TriviaBum.Questions;

import coms309.TriviaBum.Questions.Question;

public class PutInOrder extends Question {

    //answer 1 will be the answer that should be 1st in the answer order
    //answer 4 should be the answer that is selected last (least correct)
    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;
    String question;

    public PutInOrder(String correctAnswer, String incorrectAnswer1, String incorrectAnswer2, String incorrectAnswer3, String question){
        super(correctAnswer, incorrectAnswer1, incorrectAnswer2, incorrectAnswer3, question, QuestionType.PUTINORDER);
    }
}
