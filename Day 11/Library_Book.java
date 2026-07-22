package assignment9;

import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        System.out.println("=== COLLEGE EMAIL VALIDATOR ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Email: ");
        String rawEmail = sc.nextLine();

        System.out.print("Required domain (e.g., @chitkara.edu.in): ");
        String requiredDomain = sc.nextLine();

        String email = rawEmail.trim();

        int firstAtPos = email.indexOf('@');
        int lastAtPos = email.lastIndexOf('@');

        boolean isValid = true;
        String reason = "";

        if (firstAtPos == -1) {
            isValid = false;
            reason = "Missing '@' symbol.";
        } else if (firstAtPos == 0) {
            isValid = false;
            reason = "No character found before the '@' symbol.";
        } 
       
        else if (firstAtPos != lastAtPos) {
            isValid = false;
            reason = "Contains multiple '@' symbols.";
        } 
    
        else if (!email.endsWith(requiredDomain)) {
            isValid = false;
            reason = "Does not match the required college domain: " + requiredDomain;
        }

        System.out.println("\nEMAIL VALIDATION");
        System.out.println("Email : " + email);
        if (isValid) {
            System.out.println("Status: Valid college email");
        } else {
            System.out.println("Status: Invalid (" + reason + ")");
        }

        sc.close();
    }
}
