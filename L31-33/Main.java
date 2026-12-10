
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
            );

            Statement stmt = con.createStatement()
        ) {

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== STUDENT MANAGEMENT =====");
                System.out.println("1. Insert Student");
                System.out.println("2. Update Student");
                System.out.println("3. Delete Student");
                System.out.println("4. Display Students");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // INSERT
                    case 1:

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        String insertSQL =
                            "INSERT INTO Student (name, course, marks) VALUES ('"
                            + name.replace("'", "''") + "', '"
                            + course.replace("'", "''") + "', "
                            + marks + ")";

                        int inserted = stmt.executeUpdate(insertSQL);

                        System.out.println(
                            inserted + " row(s) inserted successfully."
                        );

                        break;

                    // UPDATE
                    case 2:

                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Course: ");
                        String newCourse = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        double newMarks = sc.nextDouble();

                        String updateSQL =
                            "UPDATE Student SET name = '"
                            + newName.replace("'", "''")
                            + "', course = '"
                            + newCourse.replace("'", "''")
                            + "', marks = " + newMarks
                            + " WHERE id = " + updateId;

                        int updated = stmt.executeUpdate(updateSQL);

                        System.out.println(
                            updated + " row(s) updated."
                        );

                        break;

                    // DELETE
                    case 3:

                        System.out.print("Enter Student ID: ");
                        int deleteId = sc.nextInt();

                        String deleteSQL =
                            "DELETE FROM Student WHERE id = " + deleteId;

                        int deleted = stmt.executeUpdate(deleteSQL);

                        System.out.println(
                            deleted + " row(s) deleted."
                        );

                        break;

                    // SELECT
                    case 4:

                        String selectSQL = "SELECT * FROM Student";

                        try (ResultSet rs =
                                 stmt.executeQuery(selectSQL)) {

                            System.out.println("\n===== STUDENT RECORDS =====");

                            while (rs.next()) {

                                System.out.println(
                                    "ID: " + rs.getInt("id")
                                    + " | Name: " + rs.getString("name")
                                    + " | Course: " + rs.getString("course")
                                    + " | Marks: " + rs.getDouble("marks")
                                );
                            }
                        }

                        break;

                    case 5:
                        System.out.println("Exiting Program...");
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
