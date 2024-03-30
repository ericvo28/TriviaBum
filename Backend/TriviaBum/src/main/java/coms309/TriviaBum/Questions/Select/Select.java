package coms309.TriviaBum.Questions.Select;

import coms309.TriviaBum.Questions.QuestionType;

public class Select{

    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;
    Boolean answer1correct;
    Boolean answer2correct;
    Boolean answer3correct;
    Boolean answer4correct;



    String question;

    public Select(String answer1, String answer2, String answer3, String answer4, String question,
                  Boolean answer1correct, Boolean answer2correct, Boolean answer3correct, Boolean answer4correct){
        this.answer1 = answer1;
        this.answer2 = answer2;
        this.answer3 = answer3;
        this.answer4 = answer4;
        this.answer1correct = answer1correct;
        this.answer2correct = answer2correct;
        this.answer3correct = answer3correct;
        this.answer4correct = answer4correct;
        this.questionType = QuestionType.SELECT;
    }
}
