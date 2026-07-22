import java.util.Scanner;

public class FiveSubject_Marks {
    public static void main(String[] args) {
        System.out.println("=== FIVE-SUBJECT MARKS DASHBOARD ===");
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];

        System.out.println("Enter marks for 5 subjects:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
   
            while (inputMark < 0 || inputMark > 100) {
                System.out.print("Invalid marks! Enter a value between 0 and 100: ");
                inputMark = sc.nextInt();
            }
            marks[i] = inputMark;
        }

        int total = 0;
        int passedSubjects = 0;
        int failedSubjects = 0;

        for (int i = 0; i < 5; i++) {
            total += marks[i];
            if (marks[i] >= 40) {
                passedSubjects++;
            } else {
                failedSubjects++;
            }
        }
        double average = total / 5.0;

        System.out.println("\n--- ENTERED MARKS PROFILE ---");
        for (int i = 0; i < 5; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }

        System.out.println("\nMARX DASHBOARD"); 
        System.out.println("MARX DASHBOARD".replace("X", "S")); 
        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Passed Subjects: " + passedSubjects);
        System.out.println("Failed Subjects: " + failedSubjects);
        System.out.println("=================================");

        sc.close();
    }
}
