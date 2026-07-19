import java.util.Scanner;

public class Weekly_Attendance {

    public static void main(String[] args) {
        displayTitle();
        
        Scanner sc = new Scanner(System.in);
        int[] attendance = new int[7]; 

        for (int i = 0; i < 7; i++) {
            System.out.print("Enter attendance for Day " + (i + 1) + " (1 for Present, 0 for Absent): ");
            attendance[i] = sc.nextInt();
        }

        int totalPresent = calculateTotalPresent(attendance);

        System.out.println("\n--- ATTENDANCE REPORT ---");
        System.out.println("Total Days Present in a week: " + totalPresent + " out of 7 days");
        System.out.println("-------------------------");
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== WEEKLY ATTENDANCE RECORDER ===");
    }

    static int calculateTotalPresent(int[] attendance) {
        int count = 0;
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] == 1) {
                count++; 
        }
        
    }
    return count;
}
}
