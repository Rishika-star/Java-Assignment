import java.util.Scanner;

public class Fitness_Calorie {

    public static void main(String[] args) {
        
        displayTitle(); 
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter your Weight (in kg): ");
        int weight = sc.nextInt();
        
        int totalCalories = calculateCalories(weight);
        
        displayReport(name, totalCalories);
        
        sc.close();
    }
    static void displayTitle() {
        System.out.println("=== CALORIE SYSTEM ===");
    }
    static int calculateCalories(int weight) {
        return weight * 32;
    }
    static void displayReport(String name, int totalCalories) {
        System.out.println("\n--- RESULT ---");
        System.out.println("Name: " + name);
        System.out.println("Daily Target: " + totalCalories + " kcal");
        System.out.println("--------------");
    }
}
