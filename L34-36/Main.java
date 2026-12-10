
import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "YOUR_PASSWORD";

        Scanner sc = new Scanner(System.in);

        try (
            Connection con = DriverManager.getConnection(
                url, username, password
            )
        ) {

            System.out.println("Database Connected Successfully!");

            int choice;

            do {

                System.out.println("\n===== PREPARED STATEMENT DEMO =====");
                System.out.println("1. Insert Student");
                System.out.println("2. Search Student by ID");
                System.out.println("3. Update Student");
                System.out.println("4. Display All Students");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // INSERT
                    case 1: {

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        String sql =
                            "INSERT INTO Student (name, course, marks) VALUES (?, ?, ?)";

                        try (PreparedStatement ps =
                                 con.prepareStatement(sql)) {

                            ps.setString(1, name);
                            ps.setString(2, course);
                            ps.setDouble(3, marks);

                            int rows = ps.executeUpdate();

                            System.out.println(rows + " student inserted.");
                        }

                        break;
                    }

                    // SEARCH
                    case 2: {

                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();

                        String sql =
                            "SELECT * FROM Student WHERE id = ?";

                        try (PreparedStatement ps =
                                 con.prepareStatement(sql)) {

                            ps.setInt(1, id);

                            try (ResultSet rs = ps.executeQuery()) {

                                if (rs.next()) {

                                    System.out.println("\nStudent Found!");
                                    System.out.println("ID: " + rs.getInt("id"));
                                    System.out.println("Name: " + rs.getString("name"));
                                    System.out.println("Course: " + rs.getString("course"));
                                    System.out.println("Marks: " + rs.getDouble("marks"));

                                } else {
                                    System.out.println("Student not found!");
                                }
                            }
                        }

                        break;
                    }

                    // UPDATE
                    case 3: {

                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter New Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        double marks = sc.nextDouble();

                        String sql =
                            "UPDATE Student SET name = ?, course = ?, marks = ? WHERE id = ?";

                        try (PreparedStatement ps =
                                 con.prepareStatement(sql)) {

                            ps.setString(1, name);
                            ps.setString(2, course);
                            ps.setDouble(3, marks);
                            ps.setInt(4, id);

                            int rows = ps.executeUpdate();

                            System.out.println(rows + " student updated.");
                        }

                        break;
                    }

                    // DISPLAY ALL
                    case 4: {

                        String sql = "SELECT * FROM Student";

                        try (
                            PreparedStatement ps = con.prepareStatement(sql);
                            ResultSet rs = ps.executeQuery()
                        ) {

                            System.out.println("\n===== STUDENT RECORDS =====");

                            while (rs.next()) {

                                System.out.println(
                                    rs.getInt("id") + " | " +
                                    rs.getString("name") + " | " +
                                    rs.getString("course") + " | " +
                                    rs.getDouble("marks")
                                );
                            }
                        }

                        break;
                    }

                    case 5:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 5);

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        } finally {

            sc.close();
        }
    }
}
