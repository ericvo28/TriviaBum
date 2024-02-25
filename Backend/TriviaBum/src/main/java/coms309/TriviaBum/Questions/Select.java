package coms309.TriviaBum.Questions;

public class Select extends Question{

    String correctAnswer;
    String answer2;
    String answer3;
    String answer4;

    Select(){
        super();
        this.questionType = QuestionType.PUTINORDER;
    }
}
