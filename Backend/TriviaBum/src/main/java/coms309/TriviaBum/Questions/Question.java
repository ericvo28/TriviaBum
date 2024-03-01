package coms309.TriviaBum.Questions;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public abstract class Question {

    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;
    String question;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public Question() {

    }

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

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
