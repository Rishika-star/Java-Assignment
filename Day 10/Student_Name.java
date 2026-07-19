import java.util.Scanner;

public class Student_Name {

    public static void main(String[] args) {
        displayTitle();
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        String formattedName = formatName(name);
        
        System.out.println("\n--- FORMATTED REPORT ---");
        System.out.println("Official Name: " + formattedName);
        System.out.println("------------------------");
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== STUDENT NAME FORMATTER ===");
    }

    static String formatName(String name) {
        return name.toUpperCase();
    }
}
