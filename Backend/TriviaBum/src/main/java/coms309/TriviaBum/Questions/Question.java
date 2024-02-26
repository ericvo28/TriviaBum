package coms309.TriviaBum.Questions;


public abstract class Question {

    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;
    String question;

    public QuestionType getQuestionType(){
        return this.questionType;
    }

    Question(String answer1, String answer2, String answer3, String answer4, String question,QuestionType questionType){
        this.answer1 = answer1; //THIS IS THE MOST "CORRECT" ANSWER
        this.answer2 = answer2;
        this.answer3 = answer3;
        this.answer4 = answer4; //THIS IS THE LEAST "CORRECT ANSWER"
        this.question = question;
        this.questionType = questionType;
    }
}
