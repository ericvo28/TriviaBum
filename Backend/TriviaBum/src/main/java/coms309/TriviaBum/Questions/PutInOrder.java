package coms309.TriviaBum.Questions;

import coms309.TriviaBum.Questions.Question;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PutInOrder{

    //answer 1 will be the answer that should be 1st in the answer order
    //answer 4 should be the answer that is selected last (least correct)

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;
    String question;

    public PutInOrder(String correctAnswer, String incorrectAnswer1, String incorrectAnswer2, String incorrectAnswer3, String question){
        this.answer1 = correctAnswer;
        this.answer2 = incorrectAnswer1;
        this.answer3 = incorrectAnswer2;
        this.answer4 = incorrectAnswer3;
        this.questionType = QuestionType.PUTINORDER;
    }

    public PutInOrder() {
    }

    // GETTERS AND SETTERS BELOW

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public QuestionType getQuestionType() {
        return questionType;
    }

    public void setQuestionType(QuestionType questionType) {
        this.questionType = questionType;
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

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}
