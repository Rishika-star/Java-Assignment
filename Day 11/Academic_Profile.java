import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    double cgpa;

    void displayProfile() {
        System.out.println("\n--- STUDENT ACADEMIC PROFILE ---");
        System.out.println("Name        : " + name);
        System.out.println("Roll Number : " + rollNo);
        System.out.println("CGPA        : " + cgpa);
        System.out.println("--------------------------------");
    }
}

public class Academic_Profile {
    public static void main(String[] args) {
        System.out.println("=== STUDENT PROFILE SYSTEM ===");
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();

        System.out.print("Enter Student Name: ");
        s1.name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        s1.rollNo = sc.nextInt();

        System.out.print("Enter CGPA: ");
        s1.cgpa = sc.nextDouble();

        s1.displayProfile();

        sc.close();
    }
}
