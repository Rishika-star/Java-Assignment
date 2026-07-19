import java.util.Scanner;

public class Student_Result{

    public static void main(String[] args) {
        
        displayTitle(); 
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter Total Marks Obtained (out of 300): ");
        int totalMarks = sc.nextInt();
        
        double percentage = calculatePercentage(totalMarks);
        String status = checkStatus(percentage);
        
        displayReport(name, totalMarks, percentage, status);
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== STUDENT RESULT SYSTEM ===");
    }

    static double calculatePercentage(int totalMarks) {
        return (totalMarks * 100.0) / 300.0;
    }

    static String checkStatus(double percentage) {
        if (percentage >= 40.0) {
            return "PASSED";
        } else {
            return "FAILED";
        }
    }

    static void displayReport(String name, int totalMarks, double percentage, String status) {
        System.out.println("\n--- RESULT ---");
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Status: " + status);
        System.out.println("--------------");
    }
}
