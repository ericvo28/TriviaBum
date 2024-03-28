package coms309.TriviaBum.Questions.FillBlank;


import coms309.TriviaBum.Questions.QuestionType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class FillBlank{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    QuestionType questionType;
    String answer1;
    String question;

    public FillBlank(String correctAnswer, String question){
        this.answer1 = correctAnswer;
        this.question = question;
        this.questionType = QuestionType.TRUEFALSE;
    }

    public FillBlank() {

    }


}
