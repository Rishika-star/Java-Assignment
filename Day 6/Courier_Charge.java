import java.util.Scanner;

public class Courier_Charge {
    public static void main(String[] args) {
        System.out.println("=== COURIER CHARGE CALCULATOR ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Delivery Type (1 for Local, 2 for Outstation): ");
        int deliveryType = sc.nextInt();

        while (deliveryType != 1 && deliveryType != 2) {
            System.out.print("Invalid Choice! Please enter 1 for Local or 2 for Outstation: ");
            deliveryType = sc.nextInt();
        }
        System.out.print("Enter Weight (in kg): ");
        double weight = sc.nextDouble();
        while (weight <= 0) {
            System.out.print("Weight must be greater than 0 kg. Re-enter: ");
            weight = sc.nextDouble();
        }
        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("COURIER CHARGE");

        if (deliveryType == 1) {
           
            double charge = calculateCharge(weight);

            System.out.println("Delivery: Local");
            System.out.println("Weight: " + weight + " kg");
            System.out.printf("Charge: Rs. %.2f\n", charge);
        } else {

            System.out.print("Enter Distance (in km): ");
            double distance = sc.nextDouble();
            while (distance <= 0) {
                System.out.print("Distance must be greater than 0 km. Re-enter: ");
                distance = sc.nextDouble();
            }

            double charge = calculateCharge(weight, distance);
            System.out.println("Delivery: Outstation");
            System.out.println("Weight: " + weight + " kg");
            System.out.println("Distance: " + (int)distance + " km");
            System.out.printf("Charge: Rs. %.2f\n", charge);
        }

        sc.close();
    }

    public static double calculateCharge(double weight) {
        
        return 50.0 + (weight * 15.0);
    }
    public static double calculateCharge(double weight, double distance) {
        return (weight * 50.0) + (distance * 1.0);
    }
}
