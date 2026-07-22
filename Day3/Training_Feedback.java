import java.util.Scanner;

public class Training_Feedback {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== TRAINING FEEDBACK SYSTEM ===");
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();
        System.out.print("Content rating (1-5): ");
        int contentRating = sc.nextInt();
        while (contentRating < 1 || contentRating > 5) {
            System.out.print("Invalid! Rating must be on a 1-5 scale. Re-enter Content rating: ");
            contentRating = sc.nextInt();
        }

        System.out.print("Explanation rating (1-5): ");
        int explanationRating = sc.nextInt();
        while (explanationRating < 1 || explanationRating > 5) {
            System.out.print("Invalid! Rating must be on a 1-5 scale. Re-enter Explanation rating: ");
            explanationRating = sc.nextInt();
        }

        System.out.print("Practical rating (1-5): ");
        int practicalRating = sc.nextInt();
        while (practicalRating < 1 || practicalRating > 5) {
            System.out.print("Invalid! Rating must be on a 1-5 scale. Re-enter Practical rating: ");
            practicalRating = sc.nextInt();
        }

        int totalRating = contentRating + explanationRating + practicalRating;

        double averageRating = totalRating / 3.0;

        System.out.println("\nTRAINING FEEDBACK");
        System.out.println("Student Name: " + studentName);
        System.out.println("Content: " + contentRating + "/5");
        System.out.println("Explanation: " + explanationRating + "/5");
        System.out.println("Practical Work: " + practicalRating + "/5");
        
        System.out.printf("Average Rating: %.2f/5\n", averageRating);
        System.out.println("=================================");

        sc.close();
    }
}
