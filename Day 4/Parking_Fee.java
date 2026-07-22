import java.util.Scanner;

public class Parking_Fee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== UNIVERSITY PARKING SYSTEM ===");
        System.out.println("1. Two-Wheeler (Bike)");
        System.out.println("2. Four-Wheeler (Car)");

        System.out.print("Enter vehicle type (1 or 2): ");
        int vehicleType = sc.nextInt();
        while (vehicleType != 1 && vehicleType != 2) {
            System.out.print("Invalid Choice! Please enter 1 for Two-Wheeler or 2 for Car: ");
            vehicleType = sc.nextInt();
        }

        System.out.print("Enter parking hours (1 to 12): ");
        int hours = sc.nextInt();

        while (hours < 1 || hours > 12) {
            System.out.print("Invalid hours! Parking duration must be between 1 and 12 hours: ");
            hours = sc.nextInt();
        }

        int finalFee = 0;
        String vehicleLabel = "";

        if (vehicleType == 1) {
            vehicleLabel = "Two-Wheeler";

            if (hours == 1) {
                finalFee = 10;
            } else {
                finalFee = 10 + ((hours - 1) * 5);
            }
        } else {
            vehicleLabel = "Car";

            if (hours == 1) {
                finalFee = 20;
            } else {
                finalFee = 20 + ((hours - 1) * 10);
            }
        }

        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("PARKING FEE");
        System.out.println("Vehicle: " + vehicleLabel);
        System.out.println("Hours: " + hours);
        System.out.println("Fee: Rs. " + finalFee);
        System.out.println("=================================");

        sc.close();
    }
}
