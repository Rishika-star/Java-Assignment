import java.util.Scanner;

public class Hostel_Electricity{

    public static void main(String[] args) {
        displayTitle();
        Scanner sc = new Scanner(System.in);

        int[] roomTotals = new int[2];

        for (int i = 0; i < 2; i++) {
            System.out.println("\n--- Enter Data for Room " + (i + 1) + " ---");
            System.out.print("Enter Fan units: ");
            int fan = sc.nextInt();
            System.out.print("Enter Light units: ");
            int light = sc.nextInt();
            roomTotals[i] = fan + light; 
        }
        
        int totalHostelUnits = calculateTotal(roomTotals);
        displayReport(totalHostelUnits);
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== HOSTEL ELECTRICITY TRACKER ===");
    }

    static int calculateTotal(int[] roomTotals) {
        return roomTotals[0] + roomTotals[1];
    }

    static void displayReport(int totalUnits) {
        System.out.println("\n--- ELECTRICITY REPORT ---");
        System.out.println("Total Hostel Consumption: " + totalUnits + " units");
        System.out.println("--------------------------");
    }
}
