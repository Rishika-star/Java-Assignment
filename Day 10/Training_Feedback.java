import java.util.Scanner;

public class Training_Feedback{

    public static void main(String[] args) {
        displayTitle();
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your Training Feedback: ");
        String feedback = sc.nextLine(); 

        int textLength = analyzeFeedback(feedback);
        
        System.out.println("\n--- ANALYSIS REPORT ---");
        System.out.println("Total Characters in Feedback: " + textLength);
        System.out.println("-----------------------");
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== TRAINING FEEDBACK ANALYZER ===");
    }

    static int analyzeFeedback(String text) {
        return text.length();
    }
}
