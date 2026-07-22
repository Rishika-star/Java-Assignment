import java.util.Scanner;

public class Student_Result {
    public static void main(String[] args) {
        System.out.println("=== STUDENT RESULT SYSTEM ===");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks for 5 subjects (0 to 100):");
        
        System.out.print("Subject 1: ");
        int m1 = sc.nextInt();
        while (m1 < 0 || m1 > 100) { System.out.print("Invalid! Enter 0-100: "); m1 = sc.nextInt(); }

        System.out.print("Subject 2: ");
        int m2 = sc.nextInt();
        while (m2 < 0 || m2 > 100) { System.out.print("Invalid! Enter 0-100: "); m2 = sc.nextInt(); }

        System.out.print("Subject 3: ");
        int m3 = sc.nextInt();
        while (m3 < 0 || m3 > 100) { System.out.print("Invalid! Enter 0-100: "); m3 = sc.nextInt(); }

        System.out.print("Subject 4: ");
        int m4 = sc.nextInt();
        while (m4 < 0 || m4 > 100) { System.out.print("Invalid! Enter 0-100: "); m4 = sc.nextInt(); }

        System.out.print("Subject 5: ");
        int m5 = sc.nextInt();
        while (m5 < 0 || m5 > 100) { System.out.print("Invalid! Enter 0-100: "); m5 = sc.nextInt(); }

        int total = calculateTotal(m1, m2, m3, m4, m5);

        double percentage = calculatePercentage(total, 500);

        boolean passed = isPassed(m1, m2, m3, m4, m5);

        System.out.println("\nSTUDENT RESULT");
        System.out.println("Total: " + total);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Status: " + (passed ? "PASS" : "FAIL"));
        System.out.println("=================================");

        sc.close();
    }

    public static int calculateTotal(int m1, int m2, int m3, int m4, int m5) {
        return m1 + m2 + m3 + m4 + m5;
    }

    public static double calculatePercentage(int total, int maxMarks) {
        return (total * 100.0) / maxMarks;
    }

    public static boolean isPassed(int m1, int m2, int m3, int m4, int m5) {
        return (m1 >= 40 && m2 >= 40 && m3 >= 40 && m4 >= 40 && m5 >= 40);
    }
}
