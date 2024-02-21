package coms309.TriviaBum.Questions;

public class TrueFalse extends Question{

    QuestionType questionType;
    String trueAnswer;
    String falseAnswer;

    TrueFalse(String trueAnswer, String falseAnswer){
        this.questionType = QuestionType.TRUEFALSE;
        this.trueAnswer = trueAnswer;
        this.falseAnswer = falseAnswer;
    }
}
