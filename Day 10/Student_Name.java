import java.util.Scanner;

public class Student_Name {
    public static void main(String[] args) {
        System.out.println("=== STUDENT NAME FORMATTER ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("First name: ");
        String rawFirst = sc.nextLine();
        while (rawFirst.trim().isEmpty()) {
            System.out.print("First name cannot be empty. Re-enter: ");
            rawFirst = sc.nextLine();
        }

        System.out.print("Middle name (Press Enter if none): ");
        String rawMiddle = sc.nextLine();

        System.out.print("Last name: ");
        String rawLast = sc.nextLine();
        // Validation: Ensure last name is not left completely empty
        while (rawLast.trim().isEmpty()) {
            System.out.print("Last name cannot be empty. Re-enter: ");
            rawLast = sc.nextLine();
        }
        String first = rawFirst.trim();
        String middle = rawMiddle.trim();
        String last = rawLast.trim();
        String cleanFirst = first.substring(0, 1).toUpperCase() + first.substring(1).toLowerCase();
        
        String cleanMiddle = "";
        if (!middle.isEmpty()) {
            cleanMiddle = middle.substring(0, 1).toUpperCase() + middle.substring(1).toLowerCase();
        }
        
        String cleanLast = last.substring(0, 1).toUpperCase() + last.substring(1).toLowerCase();

        String formattedName;
        if (!cleanMiddle.isEmpty()) {
            formattedName = cleanFirst + " " + cleanMiddle + " " + cleanLast;
        } else {
            formattedName = cleanFirst + " " + cleanLast;
        }

        String initialFormat;
        if (!cleanMiddle.isEmpty()) {
            initialFormat = cleanFirst.charAt(0) + ". " + cleanMiddle.charAt(0) + ". " + cleanLast;
        } else {
            initialFormat = cleanFirst.charAt(0) + ". " + cleanLast;
        }

        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("Formatted Name: " + formattedName);
        System.out.println("Initial Format: " + initialFormat);

        sc.close();
    }
}
