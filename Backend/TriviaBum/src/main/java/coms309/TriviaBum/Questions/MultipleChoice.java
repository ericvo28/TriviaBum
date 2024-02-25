package coms309.TriviaBum.Questions;

import coms309.TriviaBum.Questions.Question;

public class MultipleChoice extends Question {

    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;

    MultipleChoice(String correctAnswer, String incorrectAnswer1, String incorrectAnswer2, String incorrectAnswer3){
        super(correctAnswer, incorrectAnswer1, incorrectAnswer2, incorrectAnswer3, QuestionType.MULTIPLECHOICE);
    }
}
