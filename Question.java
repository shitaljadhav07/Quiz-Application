package Quiz;

public class Question {
    String question;
    String option1, option2, option3, option4;
    String correctOption; // A, B, C, or D

    public Question(String question_text, String option_a, String option_b,
                    String option_c, String option_d, String correct_option) {
        this.question = question_text;
        this.option1 = option_a;
        this.option2 = option_b;
        this.option3 = option_c;
        this.option4 = option_d;
        this.correctOption = correct_option;
    }
}
