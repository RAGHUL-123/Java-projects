import java.util.Scanner;

public class QuizGame {
    static int score = 0;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println(" Welcome to Brain Boost - Java Quiz Game ");

        System.out.print("\nEnter your name: ");
        String name = sc.nextLine();

        System.out.println("\nHi " + name + "! Let's start the quiz!\n");

        askQuestion("1. What is the capital of India?",
                "A. Mumbai", "B. Delhi", "C. Kolkata", "D. Chennai", 'B');

        askQuestion("2. Which data type is used to store true/false values in Java?",
                "A. int", "B. char", "C. boolean", "D. float", 'C');

        askQuestion("3. Who invented Java Programming?",
                "A. Elon Musk", "B. James Gosling", "C. Bill Gates", "D. Dennis Ritchie", 'B');

        askQuestion("4. What is the extension of Java files?",
                "A. .jav", "B. .class", "C. .java", "D. .js", 'C');

        System.out.println("\nQuiz Completed ");
        System.out.println("Total Score: " + score + "/4");

        if (score == 4) {
            System.out.println(" Excellent! You’re a Java Master!");
        } else if (score >= 2) {
            System.out.println(" Good job! Keep improving.");
        } else {
            System.out.println("Keep learning! You’ll get better.");
        }
    }
    public static void askQuestion(String question, String optA, String optB, String optC, String optD, char correctAns) {
        System.out.println(question);
        System.out.println(optA);
        System.out.println(optB);
        System.out.println(optC);
        System.out.println(optD);

        System.out.print("Enter your answer (A/B/C/D): ");
        char userAns = sc.next().toUpperCase().charAt(0);

        if (userAns == correctAns) {
            System.out.println("Correct!\n");
            score++;
        } else {
            System.out.println(" Incorrect! The correct answer was: " + correctAns + "\n");
        }
    }
}
