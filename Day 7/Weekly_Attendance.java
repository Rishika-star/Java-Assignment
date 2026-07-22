import java.util.Scanner;

public class Weekly_Attendance {
    public static void main(String[] args) {
        System.out.println("=== WEEKLY ATTENDANCE RECORDER ===");
        Scanner sc = new Scanner(System.in);

        int[] attendance = new int[7];

        System.out.println("Enter attendance for 7 days (1 for Present, 0 for Absent):");

        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            int inputVal = sc.nextInt();

            while (inputVal != 0 && inputVal != 1) {
                System.out.print("Invalid input! Enter only 1 for Present or 0 for Absent: ");
                inputVal = sc.nextInt();
            }
            
            attendance[i] = inputVal;
        }

        int presentDays = 0;
        for (int i = 0; i < 7; i++) {
            if (attendance[i] == 1) {
                presentDays++;
            }
        }

        int absentDays = 7 - presentDays;

        double attendancePercentage = (presentDays * 100.0) / 7;

        System.out.println("\n--- DAY-WISE SUMMARY ---");
        for (int i = 0; i < 7; i++) {
            System.out.println("Day " + (i + 1) + ": " + (attendance[i] == 1 ? "Present" : "Absent"));
        }
        System.out.println("\nWEEKLY ATTENDANCE");
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.printf("Attendance: %.2f%%\n", attendancePercentage);

        sc.close();
    }
}
