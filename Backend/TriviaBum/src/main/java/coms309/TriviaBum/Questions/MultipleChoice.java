package coms309.TriviaBum.Questions;

import coms309.TriviaBum.Questions.Question;

public class MultipleChoice extends Question {

    QuestionType questionType;
    String correctAnswer;
    String incorrectAnswer1;
    String incorrectAnswer2;
    String incorrectAnswer3;

    MultipleChoice(String correctAnswer, String incorrectAnswer1, String incorrectAnswer2, String incorrectAnswer3){
        this.questionType = QuestionType.MULTIPLECHOICE;
        this.correctAnswer = correctAnswer;
        this.incorrectAnswer1 = incorrectAnswer1;
        this.incorrectAnswer2 = incorrectAnswer2;
        this.incorrectAnswer3 = incorrectAnswer3;
    }
}
