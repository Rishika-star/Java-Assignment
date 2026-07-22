package assignment9;

import java.util.Scanner;

class Vehicle {
    String vehicleNumber;
    int vehicleType; 
    int hours;

    Vehicle(String vehicleNumber, int vehicleType, int hours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.hours = hours;
    }
}

class ParkingTicket {
    Vehicle vehicle;
    int fee;

    ParkingTicket(Vehicle vehicle) {
        this.vehicle = vehicle;

        this.fee = calculateFee(); 
    }

    private int calculateFee() {
        int ratePerHour = 0;
        if (vehicle.vehicleType == 1) {
            ratePerHour = 40;
        } else if (vehicle.vehicleType == 2) {
            ratePerHour = 20; 
        }
        return ratePerHour * vehicle.hours;
    }


    void printTicket() {
        System.out.println("\n--- UNIVERSITY PARKING TICKET ---");
        System.out.println("Vehicle Number: " + vehicle.vehicleNumber);
        System.out.println("Vehicle Type : " + (vehicle.vehicleType == 1 ? "Four-Wheeler (Type 1)" : "Two-Wheeler (Type 2)"));
        System.out.println("Parking Duration: " + vehicle.hours + " hours");
        System.out.println("Total Charges   : ₹" + this.fee);
        System.out.println("---------------------------------");
    }
}

public class University_Parking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== UNIVERSITY PARKING SYSTEM ===");

        System.out.print("Enter Number of vehicles: ");
        int numVehicles = sc.nextInt();

        while (numVehicles <= 0) {
            System.out.print("Invalid! Enter a valid number of vehicles: ");
            numVehicles = sc.nextInt();
        }

        ParkingTicket[] tickets = new ParkingTicket[numVehicles];
        int totalRevenue = 0;

        for (int i = 0; i < numVehicles; i++) {
            System.out.println("\nEnter details for Vehicle " + (i + 1) + ":");
            sc.nextLine(); 

            System.out.print("Vehicle Number: ");
            String vehNum = sc.nextLine();

            System.out.print("Vehicle Type (1 for Four-Wheeler, 2 for Two-Wheeler): ");
            int vehType = sc.nextInt();
            while (vehType != 1 && vehType != 2) {
                System.out.print("Invalid Type! Enter 1 or 2: ");
                vehType = sc.nextInt();
            }

            System.out.print("Hours Parked: ");
            int hours = sc.nextInt();
            while (hours <= 0) {
                System.out.print("Invalid Hours! Enter 1 or more: ");
                hours = sc.nextInt();
            }

            Vehicle vehicle = new Vehicle(vehNum, vehType, hours);
            tickets[i] = new ParkingTicket(vehicle);
            totalRevenue += tickets[i].fee;
        }

        System.out.println("\n======= GENERATING ALL TICKETS =======");
        for (int i = 0; i < numVehicles; i++) {
            tickets[i].printTicket();
        }

        System.out.println("\n======================================");
        System.out.println("   DAY-END PARKING REVENUE SUMMARY");
        System.out.println("======================================");
        System.out.println("Total Vehicles Parked: " + numVehicles);
        System.out.println("Total Revenue Earned : ₹" + totalRevenue);
        System.out.println("======================================");

        sc.close();
    }
}
