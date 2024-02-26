package coms309.TriviaBum.Questions;

public class TrueFalse extends Question{

    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;


    TrueFalse(String answer1, String answer2, String answer3, String answer4){
        super(answer1, answer2, answer3, answer4, QuestionType.TRUEFALSE);

    }
}
