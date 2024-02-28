package coms309.TriviaBum.Questions;
import jakarta.persistence.Entity;
import coms309.TriviaBum.Questions.Question;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class TrueFalse{

    QuestionType questionType;
    String correctAnswer;
    String incorrectAnswer;
    String question;
    @Id
    private int id;


    public TrueFalse(String correctAnswer, String incorrectAnswer, String question){
        this.correctAnswer = correctAnswer;
        this.incorrectAnswer = incorrectAnswer;
        this.question = question;
        this.questionType = QuestionType.TRUEFALSE;

    }

    public TrueFalse() {

    }

    //GETTERS AND SETTERS BELOW

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public String getIncorrectAnswer() {
        return incorrectAnswer;
    }

    public void setIncorrectAnswer(String incorrectAnswer) {
        this.incorrectAnswer = incorrectAnswer;
    }

    public String getQuestion(){
        return question;
    }

    public void setQuestion(String question){
        this.question = question;
    }

}
