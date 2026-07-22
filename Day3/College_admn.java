import java.util.Scanner;

public class College_admn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== COLLEGE ADMISSION FORM ===");
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Roll number: ");
        int rollNumber = sc.nextInt();
        while (rollNumber <= 0) {
            System.out.print("Invalid Roll Number! Enter a positive number: ");
            rollNumber = sc.nextInt();
        }
        sc.nextLine(); 

        System.out.print("Programme: ");
        String programme = sc.nextLine();

        System.out.print("Semester: ");
        int semester = sc.nextInt();
        while (semester < 1 || semester > 8) {
            System.out.print("Invalid Semester! Enter a value between 1 and 8: ");
            semester = sc.nextInt();
        }
        sc.nextLine(); 

        System.out.print("Email: ");
        String email = sc.nextLine();
        while (!email.contains("@")) {
            System.out.print("Invalid Email! Please enter a valid email containing '@': ");
            email = sc.nextLine();
        }

        System.out.print("City: ");
        String city = sc.nextLine();
        System.out.println("\nADMISSION PROFILE");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Programme: " + programme);
        System.out.println("Semester: " + semester);
        System.out.println("Email: " + email);
        System.out.println("City: " + city);
        System.out.println("=================================");
        sc.close();
    }
}
