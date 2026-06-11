import java.util.Scanner;
public class QuizGame {
    // Scanner object to capture user input
    static Scanner input = new Scanner(System.in);

    // Variable to track correct answers
    static int correctAnswers = 0;
    public static void main(String[] args) {
        // Display question and options to user and capture their answer
        askQuestion(
            "Which company developed Java?",
            new String[]{"Microsoft", "Apple", "Sun Microsystems", "Google"},
            "C"
        );
        askQuestion(
            "What does CPU stand for?",
            new String[]{
                "Central Process Unit", 
                "Central Processing Unit", 
                "Computer Personal Unit", 
                "Control Processing Unit"},
            "B"
        );

        askQuestion(
            "Which language is primarily used for Android development?",
            new String[]{
                "Python", 
                "Java", 
                "C++", 
                "Swift"},
            "B"
        );

        askQuestion(
            "What does HTML stand for?",
            new String[]{
                "Hyper Text Markup Language", 
                "High Text Machine Language", 
                "Hyper Transfer Markup Language", 
                "Home Tool Markup Language"},
            "A"
        );

        askQuestion(
            "Which of the following is NOT a programming language?",
            new String[]{
                "Java", 
                "Python", 
                "HTML", 
                "C++"},
            "C"
        );

        // Calculate percentage score
        double percentage = ((double) correctAnswers / 5) * 100;
        // Display final results to user
        System.out.println("\nQuiz Completed!");
        System.out.println("You got " + correctAnswers + " out of 5 correct.");
        System.out.println("Your score is: " + percentage + "%");
        input.close();

    }
    /**
     * This method displays a question, validates input,
     * checks answer using switch and if statement,
     * and updates score if correct.
     */
    
    public static void askQuestion(String question, String[] options, String correctAnswer) {
        
        // Display question and options to user
        System.out.println("\n" + question);

        System.out.println("A. " + options[0]);
        System.out.println("B. " + options[1]);
        System.out.println("C. " + options[2]);
        System.out.println("D. " + options[3]);

        // Validate user input to ensure it's A, B, C, or D
        System.out.print("Enter your answer (A/B/C/D): ");
        String answer = input.nextLine().toUpperCase();

        // Loop until valid input is received
        while (!answer.equals("A") && !answer.equals("B") &&
               !answer.equals("C") && !answer.equals("D")) {

            System.out.print("Invalid input. Enter A, B, C, or D: ");
            answer = input.nextLine().toUpperCase();
        }
        // Check if the answer is correct and update score
        switch (answer) {
            case "A":
            case "B":
            case "C":
            case "D":
                if (answer.equals(correctAnswer)) {
                    correctAnswers++;
                    System.out.println("Correct!");
                } else {
                    System.out.println("Wrong!");
                }
                break;
        }
    }

}

