import java.util.Scanner;

class Enrollment {
    String enrollmentId;
    String learnerName;
    String courseName;
    double fee;
    String paymentStatus;

    Enrollment(String enrollmentId, String learnerName, String courseName, double fee, String paymentStatus) {
        this.enrollmentId = enrollmentId;
        this.learnerName = learnerName;
        this.courseName = courseName;
        this.fee = fee;
        this.paymentStatus = paymentStatus;
    }

    Enrollment(String enrollmentId, String learnerName, String courseName, double fee) {

        this(enrollmentId, learnerName, courseName, fee, "Pending");
    }

    void displayEnrollment(String testCaseLabel) {
        System.out.println("\n--- ENROLLMENT SUMMARY (" + testCaseLabel + ") ---");
        System.out.println("Enrollment ID : " + this.enrollmentId);
        System.out.println("Learner Name  : " + this.learnerName);
        System.out.println("Course Name   : " + this.courseName);
        System.out.println("Course Fee    : ₹" + this.fee);
        System.out.println("Payment Status: " + this.paymentStatus);
        System.out.println("----------------------------------------------");
    }
}

public class Course_Enrollment {
    public static void main(String[] args) {
        System.out.println("=== UNIVERSITY COURSE ENROLLMENT ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enrollment ID: ");
        String id = sc.nextLine();

        System.out.print("Learner Name: ");
        String learner = sc.nextLine();

        System.out.print("Course Name: ");
        String course = sc.nextLine();

        System.out.print("Fee: ₹");
        double fee = sc.nextDouble();
    
        while (fee < 0) {
            System.out.print("Invalid fee! Course fee cannot be negative. Enter again: ₹");
            fee = sc.nextDouble();
        }
        sc.nextLine(); 

        Enrollment student1 = new Enrollment(id, learner, course, fee);

        Enrollment student2 = new Enrollment("E102", "Neha Sharma", "Python Core", 15000.0, "Paid");

        System.out.println("\n======= GENERATING REPORTS =======");
        student1.displayEnrollment("Omitted Status - Uses Default");
        student2.displayEnrollment("Explicit Status Provided");

        sc.close();
    }
}
