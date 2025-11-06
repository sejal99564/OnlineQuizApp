package models;

public class Question {
    private int id;
    private int quizId;
    private String text;
    private String optionA, optionB, optionC, optionD;
    private char correctOption;

    public Question() {}

    public Question(int quizId, String text, String a, String b, String c, String d, char correct) {
        this.quizId = quizId;
        this.text = text;
        this.optionA = a;
        this.optionB = b;
        this.optionC = c;
        this.optionD = d;
        this.correctOption = correct;
    }

    public int getId() { return id; }
    public int getQuizId() { return quizId; }
    public String getText() { return text; }
    public String getOptionA() { return optionA; }
    public String getOptionB() { return optionB; }
    public String getOptionC() { return optionC; }
    public String getOptionD() { return optionD; }
    public char getCorrectOption() { return correctOption; }
}
