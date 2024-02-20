package coms309.TriviaBum.Questions;

import coms309.TriviaBum.Questions.Question;

public class MultipleChoice extends Question {

    QuestionType questionType;

    MultipleChoice(){
        this.questionType = QuestionType.MULTIPLECHOICE;
    }
}
