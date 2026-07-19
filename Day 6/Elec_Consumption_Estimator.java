import java.util.Scanner;

public class Elec_Consumption_Estimator {

    public static void main(String[] args) {
        
        displayTitle(); 
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Total Units Consumed: ");
        int units = sc.nextInt();

        double totalBill = calculateBill(units);
        
        displayReport(units, totalBill);
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== ELECTRICITY CONSUMPTION ESTIMATOR ===");
    }

    static double calculateBill(int units) {
        return units * 7.0;
    }

    static void displayReport(int units, double totalBill) {
        System.out.println("\n--- ELECTRICITY BILL SUMMARY ---");
        System.out.println("Total Units Used : " + units);
        System.out.printf("Estimated Bill   : ₹%.2f\n", totalBill);
        System.out.println("--------------------------------");
    }
}
