import java.util.Scanner;

class TrainingCentreSystem {
    String name;
    int attendancePercentage;
    boolean isFeePaid;

    TrainingCentreSystem(String name, int attendancePercentage, boolean isFeePaid) {
        this.name = name;
        this.attendancePercentage = attendancePercentage;
        this.isFeePaid = isFeePaid;
    }

    void evaluateEligibility() {
        System.out.println("\n--- TRAINING CENTRE ADMIT CARD STATUS ---");
        System.out.println("Student Name: " + this.name);
        System.out.println("Attendance  : " + this.attendancePercentage + "%");
        System.out.println("Fee Paid    : " + (this.isFeePaid ? "Yes" : "No"));

        if (this.attendancePercentage >= 75 && this.isFeePaid) {
            System.out.println("Final Status: ALLOWED FOR EXAMS");
        } else {
            System.out.println("Final Status: DETAINED (Check Attendance or Pending Fees)");
        }
        System.out.println("-----------------------------------------");
    }
}

public class Fee_AttendanceSystem {
    public static void main(String[] args) {
        System.out.println("=== TRAINING CENTRE MANAGEMENT ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Attendance Percentage: ");
        int att = sc.nextInt();
        System.out.print("Is College Fees Paid? (true/false): ");
        boolean fee = sc.nextBoolean();

        TrainingCentreSystem student = new TrainingCentreSystem(name, att, fee);
        student.evaluateEligibility();

        sc.close();
    }
}
