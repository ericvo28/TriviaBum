package coms309.TriviaBum.Helpers;

public class Q4RequestParserID {
    private String answer1;
    private String answer2;
    private String answer3;
    private String answer4;
    private String question;

    private String ID;

    private String plus = "+";

    public Q4RequestParserID(String s){
        String[] tokens = s.split("%3A");
        ID = tokens[0].replace(plus," ");
        answer1 = tokens[1].replace(plus," ");
        answer2 = tokens[2].replace(plus," ");
        answer3 = tokens[3].replace(plus," ");
        answer4 = tokens[4].replace(plus," ");
        question = tokens[5].replace(plus," ");

    }

    public String getAnswer1() {
        return answer1;
    }

    public String getAnswer2() {
        return answer2;
    }

    public String getAnswer3() {
        return answer3;
    }

    public String getAnswer4() {
        return answer4;
    }

    public String getQuestion() {
        return question;
    }

    public int getID() {
        return Integer.parseInt(ID);
    }


}

