import java.util.Scanner;

public class Quiz_Response {

    public static void main(String[] args) {
        
        displayTitle(); 
        
        Scanner sc = new Scanner(System.in);

        String[] answerKey = {"A", "B", "C"};

        String[] studentResponses = new String[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter answer for Question " + (i + 1) + " (A/B/C/D): ");
            studentResponses[i] = sc.next();
        }
        
        int finalScore = evaluateQuiz(answerKey, studentResponses);

        displayResult(finalScore);
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== QUIZ RESPONSE EVALUATION ===");
    }

    static int evaluateQuiz(String[] key, String[] responses) {
        int score = 0;

        for (int i = 0; i < key.length; i++) {

            if (responses[i].equalsIgnoreCase(key[i])) {
                score++;
            }
        }
        return score;
    }

    static void displayResult(int finalScore) {
        System.out.println("\n--- QUIZ RESULT ---");
        System.out.println("Your Score: " + finalScore + " out of 3");
        System.out.println("-------------------");
    }
}
