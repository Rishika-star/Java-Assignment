import java.util.Scanner;

public class Courier_Charge{
    public static void main(String[] args) {
        displayTitle();
        
        Scanner sc = new Scanner(System.in);
        
  
        System.out.print("Enter Weight (in kg): ");
        int weight = sc.nextInt(); 
        
        System.out.print("Enter Distance (in km): ");
        int distance = sc.nextInt(); 
        
        double standardCharge = calculateCharge(weight); 

        double distanceCharge = calculateCharge(weight, distance); 
        
        System.out.println("\n--- COURIER BILL SUMMARY ---");
        System.out.println("Standard Delivery Charge: ₹" + standardCharge);
        System.out.println("Distance Delivery Charge: ₹" + distanceCharge);
        System.out.println("----------------------------");
        
        sc.close();
    }
    static void displayTitle() {
        System.out.println("=== COURIER CHARGE CALCULATOR ===");
    }
    static double calculateCharge(int weight) {
        return weight * 20.0;
    }
    static double calculateCharge(int weight, int distance) {
        return (weight * 20.0) + (distance * 0.5);
    }
}
