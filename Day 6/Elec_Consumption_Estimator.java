import java.util.Scanner;

public class Elec_Consumption_Estimator {
    public static void main(String[] args) {
        System.out.println("=== ELECTRICITY CONSUMPTION ESTIMATOR ===");
        Scanner sc = new Scanner(System.in);

        System.out.println("\nSelect Consumer Category:");
        System.out.println("1. Hostel Room");
        System.out.println("2. Laboratory");
        System.out.print("Enter choice (1-2): ");
        int choice = sc.nextInt();

        while (choice != 1 && choice != 2) {
            System.out.print("Invalid Choice! Please enter 1 for Room or 2 for Laboratory: ");
            choice = sc.nextInt();
        }

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();
        while (units < 0) {
            System.out.print("Units used cannot be negative. Re-enter: ");
            units = sc.nextInt();
        }

        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("ELECTRICITY ESTIMATE");

        if (choice == 1) {
            double totalCost = calculateBill(units);
            double perUnitRate = 6.00; 

            System.out.println("Type: Hostel Room");
            System.out.printf("Energy Charge: Rs. %.2f\n", totalCost);
            System.out.printf("Total Cost: Rs. %.2f\n", totalCost);
        } else {
 
            System.out.print("Enter Fixed Equipment Charge: ");
            double equipmentCharge = sc.nextDouble();
            while (equipmentCharge < 0) {
                System.out.print("Equipment charge cannot be negative. Re-enter: ");
                equipmentCharge = sc.nextDouble();
            }

            double totalCost = calculateBill(units, equipmentCharge);
            double energyChargeOnly = units * 6.0; 

            System.out.println("Type: Laboratory");
            System.out.printf("Energy Charge: Rs. %.2f\n", energyChargeOnly);
            System.out.printf("Equipment Charge: Rs. %.2f\n", equipmentCharge);
            System.out.printf("Total Cost: Rs. %.2f\n", totalCost);
        }

        sc.close();
    }

    public static double calculateBill(int units) {

        return units * 6.0; 
    }

    public static double calculateBill(int units, double equipmentCharge) {
        return (units * 6.0) + equipmentCharge;
    }
}
