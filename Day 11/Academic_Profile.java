import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    int marks;
    int attendance;

    void assignData(int rollNo, String name, int marks, int attendance) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    String calculateResult() {
        if (this.marks >= 40) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    void displayProfile() {
        System.out.println(this.rollNo + " - " + this.name + " - Marks: " + this.marks + 
                           " - Attendance: " + this.attendance + "% - " + this.calculateResult());
    }
}

public class Academic_Profile {
    public static void main(String[] args) {
        System.out.println("=== STUDENT PROFILE SYSTEM ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of students: ");
        int numStudents = sc.nextInt();

        while (numStudents <= 0) {
            System.out.print("Invalid! Number of students must be at least 1. Re-enter: ");
            numStudents = sc.nextInt();
        }
        Student[] batch = new Student[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            
            System.out.print("Roll Number: ");
            int roll = sc.nextInt();
            while (roll <= 0) {
                System.out.print("Invalid Roll Number! Must be a positive integer. Re-enter: ");
                roll = sc.nextInt();
            }
            sc.nextLine(); 

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Marks (0-100): ");
            int marks = sc.nextInt();
            while (marks < 0 || marks > 100) {
                System.out.print("Invalid marks! Must be between 0 and 100. Re-enter: ");
                marks = sc.nextInt();
            }

            System.out.print("Attendance % (0-100): ");
            int attendance = sc.nextInt();
            while (attendance < 0 || attendance > 100) {
                System.out.print("Invalid attendance percentage! Must be between 0 and 100. Re-enter: ");
                attendance = sc.nextInt();
            }

            batch[i] = new Student();
            batch[i].assignData(roll, name, marks, attendance);
        }
        System.out.println("\nEXPECTED OUTPUT");
        System.out.println("STUDENT PROFILES");
        for (int i = 0; i < numStudents; i++) {
            batch[i].displayProfile();
        }

        sc.close();
    }
}
