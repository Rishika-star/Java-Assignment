import java.util.Scanner;

public class Scholarship_decision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== STUDENT GRADE AND SCHOLARSHIP DECISION ===");

        System.out.print("Percentage (0-100): ");
        double percentage = sc.nextDouble();

        while (percentage < 0 || percentage > 100) {
            System.out.print("Invalid Input! Percentage must be between 0 and 100. Re-enter: ");
            percentage = sc.nextDouble();
        }

        System.out.print("Attendance % (0-100): ");
        double attendance = sc.nextDouble();

        while (attendance < 0 || attendance > 100) {
            System.out.print("Invalid Input! Attendance must be between 0 and 100. Re-enter: ");
            attendance = sc.nextDouble();
        }

        String grade = "";
        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 75) {
            grade = "A";
        } else if (percentage >= 60) {
            grade = "B";
        } else if (percentage >= 40) {
            grade = "C";
        } else {
            grade = "F (Fail)";
        }
        String scholarshipStatus = "Not Eligible";
        if (percentage >= 85.0 && attendance >= 90.0) {
            scholarshipStatus = "Eligible";
        }

        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("ACADEMIC DECISION");
        System.out.println("Grade: " + grade);
        System.out.println("Scholarship: " + scholarshipStatus);
        System.out.println("Validation: Input accepted");
        System.out.println("=================================");

        sc.close();
    }
}
