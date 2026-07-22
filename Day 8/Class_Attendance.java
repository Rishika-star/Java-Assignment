import java.util.Scanner;

public class Class_Attendance {
    public static void main(String[] args) {
        System.out.println("=== CLASS ATTENDANCE ANALYSIS ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of students: ");
        int numStudents = sc.nextInt();

        while (numStudents <= 0) {
            System.out.print("Invalid choice! Number of students must be at least 1. Re-enter: ");
            numStudents = sc.nextInt();
        }

        double[] attendanceList = new double[numStudents];

        readAttendance(attendanceList, sc);

        double classAverage = calculateAverage(attendanceList);

        int shortageCount = countShortage(attendanceList, 75.0);

        System.out.println("\nCLASS ATTENDANCE");
        System.out.printf("Class Average: %.2f%%\n", classAverage);
        System.out.println("Students Below 75%: " + shortageCount);

        sc.close();
    }

    public static void readAttendance(double[] values, Scanner sc) {
        System.out.println("\nEnter attendance percentages (0 to 100):");
        for (int i = 0; i < values.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            double inputVal = sc.nextDouble();

            while (inputVal < 0.0 || inputVal > 100.0) {
                System.out.print("Invalid percentage! Must be between 0 and 100. Re-enter: ");
                inputVal = sc.nextDouble();
            }
            values[i] = inputVal;
        }
    }

    public static double calculateAverage(double[] values) {
        double totalSum = 0;
        for (int i = 0; i < values.length; i++) {
            totalSum += values[i];
        }
        return totalSum / values.length;
    }
    public static int countShortage(double[] values, double limit) {
        int count = 0;
        for (int i = 0; i < values.length; i++) {
            if (values[i] < limit) {
                count++;
            }
        }
        return count;
    }
}
