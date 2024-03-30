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

    public QuestionType getQuestionType() {
        return questionType;
    }


    public String getAnswer1() {
        return answer1;
    }

    public void setAnswer1(String answer1) {
        this.answer1 = answer1;
    }

    public String getAnswer2() {
        return answer2;
    }

    public void setAnswer2(String answer2) {
        this.answer2 = answer2;
    }

    public String getAnswer3() {
        return answer3;
    }

    public void setAnswer3(String answer3) {
        this.answer3 = answer3;
    }

    public String getAnswer4() {
        return answer4;
    }

    public void setAnswer4(String answer4) {
        this.answer4 = answer4;
    }

    public Boolean getAnswer1correct() {
        return answer1correct;
    }

    public void setAnswer1correct(Boolean answer1correct) {
        this.answer1correct = answer1correct;
    }

    public Boolean getAnswer2correct() {
        return answer2correct;
    }

    public void setAnswer2correct(Boolean answer2correct) {
        this.answer2correct = answer2correct;
    }

    public Boolean getAnswer3correct() {
        return answer3correct;
    }

    public void setAnswer3correct(Boolean answer3correct) {
        this.answer3correct = answer3correct;
    }

    public Boolean getAnswer4correct() {
        return answer4correct;
    }

    public void setAnswer4correct(Boolean answer4correct) {
        this.answer4correct = answer4correct;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}
