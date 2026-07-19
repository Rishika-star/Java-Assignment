import java.util.Scanner;

class StudentProgress {
    String name;
    double cgpa;

    StudentProgress(String name, double cgpa) {
        this.name = name;
        this.cgpa = cgpa;
    }

    void checkProgress() {
        System.out.println("\n--- STUDENT PROGRESS REPORT ---");
        System.out.println("Student Name: " + this.name);
        System.out.println("Current CGPA: " + this.cgpa);
        
        if (this.cgpa >= 7.5) {
            System.out.println("Status      : Eligible for Campus Placements!");
        } else {
            System.out.println("Status      : Needs Improvement (Below 7.5 CGPA)");
        }
        System.out.println("--------------------------------");
    }
}

public class Student_ProgressManager {
    public static void main(String[] args) {
        System.out.println("=== COLLEGE STUDENT PROGRESS MANAGER ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Student CGPA: ");
        double cgpa = sc.nextDouble();

        StudentProgress student = new StudentProgress(name, cgpa);
        student.checkProgress();

        sc.close();
    }
}
