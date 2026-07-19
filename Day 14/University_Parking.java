import java.util.Scanner;

class ParkingTicket {
    String vehicleNumber;
    String vehicleType; 

    ParkingTicket(String vehicleNumber, String vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    void generateTicket() {
        int charge = 0;
        
        if (this.vehicleType.equalsIgnoreCase("Car")) {
            charge = 50;
        } else if (this.vehicleType.equalsIgnoreCase("Bike")) {
            charge = 20;
        }

        System.out.println("\n--- UNIVERSITY PARKING TICKET ---");
        System.out.println("Vehicle Number: " + this.vehicleNumber);
        System.out.println("Vehicle Type  : " + this.vehicleType);
        System.out.println("Total Charges : ₹" + charge);
        System.out.println("---------------------------------");
    }
}

public class University_Parking{
    public static void main(String[] args) {
        System.out.println("=== UNIVERSITY PARKING SYSTEM ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Vehicle Number (e.g., PB-65-XXXX): ");
        String vegNum = sc.nextLine();
        System.out.print("Enter Vehicle Type (Car / Bike): ");
        String vegType = sc.next();

        ParkingTicket ticket = new ParkingTicket(vegNum, vegType);
        ticket.generateTicket();

        sc.close();
    }
}
