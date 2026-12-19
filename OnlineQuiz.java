
import java.util.Scanner;

public class OnlineQuiz {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "1. Which language is used for Android development?",
            "2. Which keyword creates a class in Java?",
            "3. Which method is the starting point of Java?",
            "4. Which data type stores whole numbers?",
            "5. Which symbol ends a Java statement?"
        };

        String[][] options = {
            {"A. HTML", "B. Java", "C. CSS", "D. SQL"},
            {"A. class", "B. create", "C. object", "D. define"},
            {"A. start()", "B. run()", "C. main()", "D. print()"},
            {"A. float", "B. String", "C. int", "D. boolean"},
            {"A. :", "B. ;", "C. ,", "D. ."}
        };

        char[] answers = {'B', 'A', 'C', 'C', 'B'};

        int score = 0;

        System.out.println("===== ONLINE QUIZ APPLICATION =====");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = Character.toUpperCase(sc.next().charAt(0));

            if (userAnswer == answers[i]) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (questions.length - score));
        System.out.println("Your Score: " + score + "/" + questions.length);

        sc.close();
    }
}
