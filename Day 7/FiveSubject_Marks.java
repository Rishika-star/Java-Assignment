import java.util.Scanner;

public class FiveSubject_Marks {

    public static void main(String[] args) {
        displayTitle();
        
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5]; 

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Marks for Subject " + (i + 1) + " (out of 100): ");
            marks[i] = sc.nextInt();
        }

        int totalMarks = calculateTotalMarks(marks);

        System.out.println("\n--- MARKS DASHBOARD ---");
        System.out.println("Total Marks Obtained: " + totalMarks + " out of 500");
        System.out.println("-----------------------");
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== FIVE-SUBJECT MARKS DASHBOARD ===");
    }

    static int calculateTotalMarks(int[] marks) {
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i]; 
        }
        return sum;
    }
}
