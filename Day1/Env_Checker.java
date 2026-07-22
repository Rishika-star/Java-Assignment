import java.util.Scanner;

public class Env_Checker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== JAVA ENVIRONMENT READINESS FORM ===");

        System.out.print("Student name: ");
        String studentName = sc.nextLine();

        while (studentName.trim().isEmpty()) {
            System.out.print("Invalid Input! Student name cannot be empty. Re-enter: ");
            studentName = sc.nextLine();
        }

        System.out.print("Laboratory name: ");
        String laboratoryName = sc.nextLine();

        while (laboratoryName.trim().isEmpty()) {
            System.out.print("Invalid Input! Laboratory name cannot be empty. Re-enter: ");
            laboratoryName = sc.nextLine();
        }

        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("JAVA LAB READINESS CHECK");
        System.out.println("Student Name: " + studentName.trim());
        System.out.println("Laboratory: " + laboratoryName.trim());
        System.out.println("Status: Java environment is ready.");

        System.out.println("Compile: javac LabReadinessChecker.java");
        System.out.println("Run: java LabReadinessChecker");
        System.out.println("=========================================");

        sc.close();
    }
}
