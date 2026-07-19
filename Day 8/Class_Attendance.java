import java.util.Scanner;

public class Class_Attendance {

    public static void main(String[] args) {
        displayTitle();
        Scanner sc = new Scanner(System.in);
        
        double[] attendanceList = new double[5]; 

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter attendance % for Student " + (i + 1) + ": ");
            attendanceList[i] = sc.nextDouble();
        }

        int shortAttendanceCount = countShortAttendance(attendanceList);
        
        System.out.println("\n--- ANALYSIS REPORT ---");
        System.out.println("Students with short attendance (<75%): " + shortAttendanceCount);
        System.out.println("-----------------------");
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== CLASS ATTENDANCE ANALYSIS ===");
    }

    static int countShortAttendance(double[] list) {
        int count = 0;
        for (int i = 0; i < list.length; i++) {
            if (list[i] < 75.0) {
                count++;
            }
        }
        return count;
    }
}
