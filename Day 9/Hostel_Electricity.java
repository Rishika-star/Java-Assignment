import java.util.Scanner;

public class Hostel_Electricity {
    public static void main(String[] args) {
        System.out.println("=== HOSTEL ELECTRICITY TRACKER ===");
        Scanner sc = new Scanner(System.in);

        int[][] electricityMatrix = new int[4][7];
        int totalHostelConsumption = 0;

        System.out.println("Enter units for 4 rooms over 7 days:");
        for (int i = 0; i < 4; i++) {
            System.out.println("\n[Entering data for Room " + (i + 1) + "]");
            for (int j = 0; j < 7; j++) {
                System.out.print("Day " + (j + 1) + " Units: ");
                int inputUnits = sc.nextInt();

                while (inputUnits < 0) {
                    System.out.print("Invalid input! Units cannot be negative. Enter again: ");
                    inputUnits = sc.nextInt();
                }
                electricityMatrix[i][j] = inputUnits;
            }
        }

        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("=================================================");

        for (int i = 0; i < 4; i++) {
            
            int roomWeeklyTotal = 0;
            for (int j = 0; j < 7; j++) {
                roomWeeklyTotal += electricityMatrix[i][j];
            }
            totalHostelConsumption += roomWeeklyTotal;

            System.out.println("Room " + (i + 1) + " Weekly Units: " + roomWeeklyTotal);
        }

        System.out.println("-------------------------------------------------");
        System.out.println("Total Hostel Consumption: " + totalHostelConsumption + " units");
        System.out.println("=================================================");

        sc.close();
    }
}
