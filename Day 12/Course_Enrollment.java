import java.util.Scanner;

class Course {
    String studentName;
    String courseName;

    Course(String studentName, String courseName) {
        this.studentName = studentName;
        this.courseName = courseName;
    }

    void displayEnrollment() {
        System.out.println("\n--- ENROLLMENT SUCCESSFUL ---");
        System.out.println("Student Name: " + studentName);
        System.out.println("Enrolled In : " + courseName);
        System.out.println("-----------------------------");
    }
}

public class Course_Enrollment{
    public static void main(String[] args) {
        System.out.println("=== UNIVERSITY COURSE ENROLLMENT ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String student = sc.nextLine();
        System.out.print("Enter Course Name (e.g., Java, C++): ");
        String course = sc.nextLine();

        Course studentCourse = new Course(student, course);
        studentCourse.displayEnrollment();

        sc.close();
    }
}
