import java.util.Scanner;

class RoomBooking {
    int roomNumber;
    String roomType;
    boolean isBooked;

    RoomBooking(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.isBooked = true; 
    }

    void displayBookingDetails() {
        System.out.println("\n--- BOOKING CONFIRMATION ---");
        System.out.println("Room Number : " + roomNumber);
        System.out.println("Room Type   : " + roomType);
        System.out.println("Status      : " + (isBooked ? "Confirmed" : "Pending"));
        System.out.println("----------------------------");
    }
}

public class Hotel_RoomBooking{
    public static void main(String[] args) {
        System.out.println("=== HOTEL ROOM BOOKING ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Number: ");
        int num = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Room Type (AC / Non-AC): ");
        String type = sc.nextLine();

        RoomBooking booking = new RoomBooking(num, type);
        booking.displayBookingDetails();

        sc.close();
    }
}
