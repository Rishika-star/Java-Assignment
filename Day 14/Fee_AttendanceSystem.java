import java.util.Scanner;

class Learner {
    String id;
    String name;
    double courseFee;
    double amountPaid;
    int[] attendance = new int[7];

    Learner(String id, String name, double courseFee, double amountPaid, int[] attendance) {
        this.id = id;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;
        this.attendance = attendance;
    }

    public double calculatePendingFee() {
        return this.courseFee - this.amountPaid;
    }

    public double calculateAttendancePercentage() {
        int presentDays = 0;
        for (int i = 0; i < 7; i++) {
            if (this.attendance[i] == 1) {
                presentDays++;
            }
        }
      
        return ((double) presentDays / 7) * 100;
    }

    public boolean isCertificateEligible() {
        double pendingFee = calculatePendingFee();
        double attendancePercent = calculateAttendancePercentage();
        return (pendingFee <= 0 && attendancePercent >= 75.0);
    }

    public void printReport() {
        System.out.println("\nLEARNER REPORT");
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.printf("Pending Fee: Rs. %.2f\n", calculatePendingFee());
        System.out.printf("Attendance: %.2f%%\n", calculateAttendancePercentage());
        
        if (isCertificateEligible()) {
            System.out.println("Certificate Status: ELIGIBLE FOR COMPLETION CERTIFICATE");
        } else {
            System.out.println("Certificate Status: NOT ELIGIBLE (Pending Fee or Low Attendance)");
        }
        System.out.println("--------------------------------");
    }
}

public class Fee_AttendanceSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== TRAINING PROGRAMME REGISTRATION ===");

        System.out.print("Learner ID: ");
        String id = sc.nextLine();
        
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Course fee: ");
        double fee = sc.nextDouble();
        while (fee < 0) {
            System.out.print("Invalid! Course fee cannot be negative. Enter again: ");
            fee = sc.nextDouble();
        }
  
        System.out.print("Amount paid: ");
        double paid = sc.nextDouble();
        while (paid < 0 || paid > fee) {
            System.out.print("Invalid! Amount paid cannot be negative or more than course fee. Enter again: ");
            paid = sc.nextDouble();
        }

        int[] attArray = new int[7];
        System.out.print("Attendance (Enter 1 for Present, 0 for Absent for 7 sessions): ");
        for (int i = 0; i < 7; i++) {
            int val = sc.nextInt();

            while (val != 0 && val != 1) {
                System.out.print("Invalid input! Enter only 0 or 1 for session " + (i + 1) + ": ");
                val = sc.nextInt();
            }
            attArray[i] = val;
        }
        

        Learner learner1 = new Learner(id, name, fee, paid, attArray);
        
        learner1.printReport();
        
        sc.close();
    }
}
