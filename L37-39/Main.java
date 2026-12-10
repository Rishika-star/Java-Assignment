
import java.sql.*;
import java.util.Scanner;

public class Main {

    static final String URL =
            "jdbc:mysql://localhost:3306/student_db";

    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    static Scanner sc = new Scanner(System.in);

    // 1. Add Student
    public static void addStudent(Connection con)
            throws SQLException {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        String sql =
                "INSERT INTO Student (name, course, marks) VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, course);
            ps.setDouble(3, marks);

            int rows = ps.executeUpdate();

            System.out.println(rows + " Student Added Successfully!");
        }
    }

    // 2. Display All Students
    public static void displayStudents(Connection con)
            throws SQLException {

        String sql = "SELECT * FROM Student";

        try (
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            System.out.println("\n===== ALL STUDENTS =====");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id")
                        + " | Name: " + rs.getString("name")
                        + " | Course: " + rs.getString("course")
                        + " | Marks: " + rs.getDouble("marks")
                );
            }
        }
    }

    // 3. Search Student by ID
    public static void searchStudent(Connection con)
            throws SQLException {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "SELECT * FROM Student WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\nStudent Found!");

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Course: " + rs.getString("course"));
                    System.out.println("Marks: " + rs.getDouble("marks"));

                } else {

                    System.out.println("Student Not Found!");
                }
            }
        }
    }

    // 4. Update Student
    public static void updateStudent(Connection con)
            throws SQLException {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Course: ");
        String course = sc.nextLine();

        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        String sql =
                "UPDATE Student SET name = ?, course = ?, marks = ? WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, course);
            ps.setDouble(3, marks);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student ID Not Found!");
            }
        }
    }

    // 5. Delete Student
    public static void deleteStudent(Connection con)
            throws SQLException {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM Student WHERE id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student ID Not Found!");
            }
        }
    }

    // Main Method
    public static void main(String[] args) {

        try (Connection con =
                DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.println("Database Connected Successfully!");

            int choice;

            do {

                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. Display All Students");
                System.out.println("3. Search Student by ID");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");

                System.out.print("Enter Your Choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        addStudent(con);
                        break;

                    case 2:
                        displayStudents(con);
                        break;

                    case 3:
                        searchStudent(con);
                        break;

                    case 4:
                        updateStudent(con);
                        break;

                    case 5:
                        deleteStudent(con);
                        break;

                    case 6:
                        System.out.println("Exiting Application...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 6);

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }

        sc.close();
    }
}
