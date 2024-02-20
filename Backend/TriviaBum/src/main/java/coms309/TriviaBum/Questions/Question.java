package coms309.TriviaBum.Questions;

public abstract class Question {

    QuestionType questionType;

    protected QuestionType getQuestionType(){
        return this.questionType;
    }
}
