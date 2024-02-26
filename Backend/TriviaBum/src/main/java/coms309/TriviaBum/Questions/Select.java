package coms309.TriviaBum.Questions;

public class Select extends Question{

    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;


    Select(String answer1, String answer2, String answer3, String answer4){
        super(answer1, answer2, answer3, answer4, QuestionType.SELECT);

    }
}
