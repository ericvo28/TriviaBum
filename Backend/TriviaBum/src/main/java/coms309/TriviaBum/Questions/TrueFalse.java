package coms309.TriviaBum.Questions;

public class TrueFalse extends Question{

    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;
    String question;

    public TrueFalse(String correctAnswer, String incorrectAnswer1, String incorrectAnswer2, String incorrectAnswer3, String question){
        super(correctAnswer, incorrectAnswer1, incorrectAnswer2, incorrectAnswer3, question, QuestionType.TRUEFALSE);

    }
}
