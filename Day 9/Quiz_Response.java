import java.util.Scanner;

public class Quiz_Response {
    public static void main(String[] args) {
        System.out.println("=== QUIZ RESPONSE EVALUATION ===");
        Scanner sc = new Scanner(System.in);

        char[] answerKey = {'A', 'B', 'C', 'D', 'A', 'B', 'C', 'D', 'A', 'B'};

        char[] studentResponses = new char[10];

        int correctCount = 0;
        int incorrectCount = 0;
        int unattemptedCount = 0;

        System.out.println("Enter student responses for 10 questions.");
        System.out.println("Valid choices: A, B, C, D or X (for unattempted)");

        for (int i = 0; i < 10; i++) {
            System.out.print("Question " + (i + 1) + ": ");

            char response = sc.next().toUpperCase().charAt(0);

            while (response != 'A' && response != 'B' && response != 'C' && response != 'D' && response != 'X') {
                System.out.print("Invalid input! Please enter only A, B, C, D, or X: ");
                response = sc.next().toUpperCase().charAt(0);
            }

            studentResponses[i] = response;
        }
        for (int i = 0; i < 10; i++) {
            if (studentResponses[i] == 'X') {
                unattemptedCount++;
            } else if (studentResponses[i] == answerKey[i]) {
                correctCount++;
            } else {
                incorrectCount++;
            }
        }

        int score = correctCount * 1; 

        System.out.println("\nQUIZ RESULT");
        System.out.println("Correct Answers: " + correctCount);
        System.out.println("Incorrect Answers: " + incorrectCount);
        System.out.println("Unattempted: " + unattemptedCount);
        System.out.println("---------------------------------");
        System.out.println("Final Marks: " + score + " out of 10");
        System.out.println("=================================");

        sc.close();
    }
}
