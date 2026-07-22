import java.util.Scanner;

public class Sem_Result {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== UNIVERSITY SEMESTER RESULT CALCULATOR ===");

        int sub1, sub2, sub3, sub4, sub5;

        System.out.println("Enter marks for 5 subjects:");
        
        System.out.print("Subject 1: ");
        sub1 = sc.nextInt();
        while (sub1 < 0 || sub1 > 100) {
            System.out.print("Invalid marks! Enter between 0 and 100: ");
            sub1 = sc.nextInt();
        }

        System.out.print("Subject 2: ");
        sub2 = sc.nextInt();
        while (sub2 < 0 || sub2 > 100) {
            System.out.print("Invalid marks! Enter between 0 and 100: ");
            sub2 = sc.nextInt();
        }

        System.out.print("Subject 3: ");
        sub3 = sc.nextInt();
        while (sub3 < 0 || sub3 > 100) {
            System.out.print("Invalid marks! Enter between 0 and 100: ");
            sub3 = sc.nextInt();
        }

        System.out.print("Subject 4: ");
        sub4 = sc.nextInt();
        while (sub4 < 0 || sub4 > 100) {
            System.out.print("Invalid marks! Enter between 0 and 100: ");
            sub4 = sc.nextInt();
        }

        System.out.print("Subject 5: ");
        sub5 = sc.nextInt();
        while (sub5 < 0 || sub5 > 100) {
            System.out.print("Invalid marks! Enter between 0 and 100: ");
            sub5 = sc.nextInt();
        }

        int total = sub1 + sub2 + sub3 + sub4 + sub5;

        double percentage = total / 5.0;

        boolean isPassed = (percentage >= 40.0);

        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("SEMESTER RESULT");
        System.out.println("Total Marks: " + total + " / 500");
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Result: " + (isPassed ? "PASS" : "FAIL"));
        System.out.println("=================================");

        sc.close();
    }
}
