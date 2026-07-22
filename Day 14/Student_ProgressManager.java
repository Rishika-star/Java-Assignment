import java.util.Scanner;

class Student {
    int rollNumber;
    String name;
    int[] marks = new int[5]; 
    int attendance;

    Student(int rollNumber, String name, int[] marks, int attendance) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    int calculateTotal() {
        int total = 0;
        for (int mark : this.marks) {
            total += mark;
        }
        return total;
    }

    double calculateAverage() {
        return calculateTotal() / 5.0;
    }

    String getResultStatus() {
        for (int mark : this.marks) {
            if (mark < 40) {
                return "FAIL";
            }
        }
        return "PASS";
    }

    String getAttendanceStatus() {
        if (this.attendance < 75) {
            return "SHORTAGE";
        }
        return "NORMAL";
    }
}

public class Student_ProgressManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== COLLEGE STUDENT PROGRESS MANAGER ===");

        System.out.print("Number of students: ");
        int numStudents = sc.nextInt();

        while (numStudents <= 0) {
            System.out.print("Invalid! Enter a valid number of students: ");
            numStudents = sc.nextInt();
        }

        Student[] batch = new Student[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            
            System.out.print("Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Name: ");
            String name = sc.nextLine();

            int[] tempMarks = new int[5];
            System.out.print("Enter Marks for 5 subjects (0 to 100): ");
            for (int j = 0; j < 5; j++) {
                int m = sc.nextInt();
                while (m < 0 || m > 100) {
                    System.out.print("Invalid Marks! Enter again for Subject " + (j + 1) + ": ");
                    m = sc.nextInt();
                }
                tempMarks[j] = m;
            }

            System.out.print("Attendance Percentage (0 to 100): ");
            int att = sc.nextInt();
            while (att < 0 || att > 100) {
                System.out.print("Invalid Percentage! Enter between 0 and 100: ");
                att = sc.nextInt();
            }

            batch[i] = new Student(roll, name, tempMarks, att);
        }

        System.out.println("\n========================================================================");
        System.out.println("                         COMPLETE CLASS REPORT                          ");
        System.out.println("========================================================================");
        System.out.printf("%-10s %-15s %-7s %-10s %-8s %-12s\n", "Roll No", "Name", "Total", "Average", "Result", "Attendance");
        System.out.println("------------------------------------------------------------------------");

        double classTotalSum = 0;

        for (int i = 0; i < numStudents; i++) {
            int total = batch[i].calculateTotal();
            double avg = batch[i].calculateAverage();
            classTotalSum += total;

            System.out.printf("%-10d %-15s %-7d %-10.2f %-8s %-12s\n", 
                batch[i].rollNumber, 
                batch[i].name, 
                total, 
                avg, 
                batch[i].getResultStatus(), 
                batch[i].attendance + "% (" + batch[i].getAttendanceStatus() + ")"
            );
        }

        System.out.println("------------------------------------------------------------------------");
        System.out.printf("Class Total Marks Cumulative: %.0f\n", classTotalSum);
        System.out.printf("Class Average Marks per Student: %.2f\n", (classTotalSum / numStudents));
        System.out.println("========================================================================");

        sc.close();
    }
}
