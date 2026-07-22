import java.util.Scanner;

public class Exec_JVM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== JVM EXECUTION JOURNEY DEMONSTRATOR ===");

        System.out.print("Student name: ");
        String studentName = sc.nextLine();

        while (studentName.trim().isEmpty()) {
            System.out.print("Invalid Input! Student name cannot be empty. Re-enter: ");
            studentName = sc.nextLine();
        }

        String stage1 = "Java Source Code (.java)";
        String stage2 = "Java Compiler (javac)";
        String stage3 = "Bytecode (.class)";
        String stage4 = "Class Loader";
        String stage5 = "JVM Execution Engine";
        String stage6 = "Machine Output.";

        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("JVM EXECUTION JOURNEY");
        System.out.println("Student: " + studentName.trim());
        System.out.println("1. " + stage1);
        System.out.println("2. " + stage2);
        System.out.println("3. " + stage3);
        System.out.println("4. " + stage4);
        System.out.println("5. " + stage5);
        System.out.println("6. " + stage6);
        System.out.println("=========================================");

        sc.close();
    }
}
