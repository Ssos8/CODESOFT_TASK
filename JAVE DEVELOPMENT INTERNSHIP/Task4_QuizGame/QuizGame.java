import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class QuizGame {

    static Scanner scanner = new Scanner(System.in);
    static int score = 0;
    static int correctAnswers = 0;
    static int incorrectAnswers = 0;

    public static void main(String[] args) {

        String[] questions = {
            "Which language is used to develop Android applications?",
            "Which keyword is used to create a class in Java?",
            "Which method is the starting point of a Java program?",
            "Which data type is used to store whole numbers?",
            "Which symbol is used to end a statement in Java?"
        };

        String[][] options = {
            {"A. Java", "B. HTML", "C. CSS", "D. SQL"},
            {"A. function", "B. class", "C. define", "D. new"},
            {"A. start()", "B. run()", "C. main()", "D. begin()"},
            {"A. String", "B. double", "C. int", "D. boolean"},
            {"A. :", "B. .", "C. ,", "D. ;"}
        };

        String[] correctAnswersList = {"A", "B", "C", "C", "D"};

        System.out.println("=================================");
        System.out.println("        JAVA QUIZ GAME");
        System.out.println("=================================");
        System.out.println("You have 10 seconds for each question.");
        System.out.println();

        for (int i = 0; i < questions.length; i++) {

            System.out.println("---------------------------------");
            System.out.println("Question " + (i + 1) + " of " + questions.length);
            System.out.println(questions[i]);
            System.out.println();

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.println();
            System.out.println("You have 10 seconds to answer.");

            String answer = getAnswerWithTimer();

            if (answer == null) {
                System.out.println("⏰ Time's up!");
                incorrectAnswers++;
            } else if (answer.equalsIgnoreCase(correctAnswersList[i])) {
                System.out.println("Correct! 🎉");
                score += 10;
                correctAnswers++;
            } else {
                System.out.println("Incorrect!");
                System.out.println("Correct answer: " + correctAnswersList[i]);
                incorrectAnswers++;
            }

            System.out.println();
        }

        displayResults();
        scanner.close();
    }

    public static String getAnswerWithTimer() {

        final String[] answer = {null};

        Timer timer = new Timer();

        TimerTask timerTask = new TimerTask() {

            @Override
            public void run() {
                System.out.println("\n⏰ Time's up!");
                System.out.println("Moving to the next question...");
            }
        };

        timer.schedule(timerTask, 10000);

        System.out.print("Enter your answer (A/B/C/D): ");

        try {
            answer[0] = scanner.nextLine().trim();

            if (!timerTask.cancel()) {
                answer[0] = null;
            }

        } catch (Exception e) {
            answer[0] = null;
        }

        timer.cancel();

        return answer[0];
    }

    public static void displayResults() {

        System.out.println("=================================");
        System.out.println("          QUIZ RESULTS");
        System.out.println("=================================");

        System.out.println("Total Questions : 5");
        System.out.println("Correct Answers : " + correctAnswers);
        System.out.println("Incorrect Answers : " + incorrectAnswers);
        System.out.println("Final Score     : " + score + "/50");

        if (score >= 40) {
            System.out.println("Excellent work! 🏆");
        } else if (score >= 30) {
            System.out.println("Good job! 👍");
        } else {
            System.out.println("Keep practicing! 💪");
        }

        System.out.println("=================================");
    }
}