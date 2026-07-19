import java.util.Scanner;

public class Internal_Assessment {

    public static void main(String[] args) {
        displayTitle();
        Scanner sc = new Scanner(System.in);
        
        double[] marks = new double[3]; 
        
        System.out.print("Enter Attendance Marks (out of 10): ");
        marks[0] = sc.nextDouble();
        
        System.out.print("Enter Assignment Marks (out of 20): ");
        marks[1] = sc.nextDouble();
        
        System.out.print("Enter Mid-Term Marks (out of 30): ");
        marks[2] = sc.nextDouble();

        double totalInternal = calculateTotalScore(marks);
        
        System.out.println("\n--- ASSESSMENT SUMMARY ---");
        System.out.printf("Total Internal Score: %.2f out of 60\n", totalInternal);
        System.out.println("--------------------------");
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== INTERNAL ASSESSMENT SUMMARY ===");
    }

    static double calculateTotalScore(double[] componentMarks) {
        double total = 0;
        for (int i = 0; i < componentMarks.length; i++) {
            total = total + componentMarks[i];
        }
        return total;
    }
}
