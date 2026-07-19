import java.util.Scanner;

public class Campus_Area{


    public static void main(String[] args) {
        
        displayTitle();
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Campus Length (in meters): ");
        int length = sc.nextInt();
        
        System.out.print("Enter Campus Breadth (in meters): ");
        int breadth = sc.nextInt();
        
        int totalArea = calculateCampusArea(length, breadth);
        
        displayResult(totalArea);
        
        sc.close();
    }
    static void displayTitle() {
        System.out.println("=== CAMPUS AREA CALCULATOR ===");
    }
    static int calculateCampusArea(int length, int breadth) {
        return length * breadth;
    }

    static void displayResult(int totalArea) {
        System.out.println("\n--- RESULT ---");
        System.out.println("Total Campus Area: " + totalArea + " sq.meters");
        System.out.println("--------------");
    }
}
