import java.util.Scanner;

public class Email_Validator {

    public static void main(String[] args) {
        displayTitle();
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your College Email ID: ");
        String email = sc.next();

        boolean isValid = validateEmail(email);
 
        displayResult(isValid);
        
        sc.close();
    }

    static void displayTitle() {
        System.out.println("=== COLLEGE EMAIL VALIDATOR ===");
    }

    static boolean validateEmail(String email) {
        return email.contains("@chitkara.edu.in");
    }

    static void displayResult(boolean isValid) {
        System.out.println("\n--- VALIDATION RESULT ---");
        if (isValid) {
            System.out.println("Status: VALID College Email");
        } else {
            System.out.println("Status: INVALID! Must use @chitkara.edu.in");
        }
        System.out.println("-------------------------");
    }
}
