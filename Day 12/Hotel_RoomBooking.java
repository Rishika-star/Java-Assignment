import java.util.Scanner;

class Room {
    int roomNumber;
    String roomType;
    double dailyRate;
    boolean isAvailable;

    Room(int roomNumber, String roomType, double dailyRate, boolean isAvailable) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        this.isAvailable = isAvailable;
    }

    void bookRoom(int days) {
   
        if (!this.isAvailable) {
            System.out.println("\nBooking Status: Sorry, Room " + this.roomNumber + " is already occupied!");
            return;
        }

        double stayAmount = this.dailyRate * days;
        this.isAvailable = false; 
        System.out.println("\n--- ROOM BOOKING CONFIRMATION ---");
        System.out.println("Room Number  : " + this.roomNumber);
        System.out.println("Room Type    : " + this.roomType);
        System.out.println("Daily Rate   : ₹" + this.dailyRate);
        System.out.println("Stay Duration: " + days + " Days");
        System.out.println("Total Amount : ₹" + stayAmount);
        System.out.println("Status       : Booking Confirmed");
        System.out.println("---------------------------------");
    }
}

public class Hotel_RoomBooking {
    public static void main(String[] args) {
        System.out.println("=== HOTEL PROPERTY RESERVATION ===");
        Scanner sc = new Scanner(System.in);

        Room[] hotelInventory = new Room[3];
        hotelInventory[0] = new Room(101, "Standard", 1200.0, true);
        hotelInventory[1] = new Room(202, "Executive", 1800.0, false); 
        hotelInventory[2] = new Room(305, "Deluxe", 2500.0, true);    

        System.out.print("Enter Room Number to book (101, 202, 305): ");
        int selectedRoomNum = sc.nextInt();

        System.out.print("Enter Number of Stay Days: ");
        int stayDays = sc.nextInt();
        
        while (stayDays <= 0) {
            System.out.print("Invalid duration! Enter a duration of 1 or more days: ");
            stayDays = sc.nextInt();
        }

        boolean matched = false;
        for (int i = 0; i < hotelInventory.length; i++) {
            if (hotelInventory[i].roomNumber == selectedRoomNum) {
                hotelInventory[i].bookRoom(stayDays);
                matched = true;
                break;
            }
        }

        if (!matched) {
            System.out.println("\nBooking Status: Error! Room number " + selectedRoomNum + " does not exist.");
        }

        sc.close();
    }
}
