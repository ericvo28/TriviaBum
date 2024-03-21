package coms309.TriviaBum.Questions;
import jakarta.persistence.Entity;
import coms309.TriviaBum.Questions.Question;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class MultipleChoice{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    QuestionType questionType;
    String answer1;
    String answer2;
    String answer3;
    String answer4;
    String question;


    /**
     *
     * @param correctAnswer the correct answer string
     * @param incorrectAnswer1 one of the incorrect answer strings
     * @param incorrectAnswer2 one of the incorrect answer strings
     * @param incorrectAnswer3 one of the incorrect answer strings
     * @param question the question string
     */
    public MultipleChoice(String correctAnswer, String incorrectAnswer1, String incorrectAnswer2, String incorrectAnswer3, String question){
        this.answer1 = correctAnswer;
        this.answer2 = incorrectAnswer1;
        this.answer3 = incorrectAnswer2;
        this.answer4 = incorrectAnswer3;
        this.question = question;
        this.questionType = QuestionType.MULTIPLECHOICE;
    }

    public MultipleChoice() {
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
