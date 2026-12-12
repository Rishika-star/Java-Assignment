import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JDBCCrudDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/java_lab";
        String username = "root";
        String password = "Rishika@2311";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO students VALUES (?, ?, ?)"
                    );

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, course);

                    System.out.println("Rows inserted: " + ps.executeUpdate());
                    ps.close();

                } else if (choice == 2) {
                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM students"
                    );

                    ResultSet rs = ps.executeQuery();

                    while (rs.next()) {
                        System.out.println(
                            rs.getInt("id") + " " +
                            rs.getString("name") + " " +
                            rs.getString("course")
                        );
                    }

                    rs.close();
                    ps.close();

                } else if (choice == 3) {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter new course: ");
                    String course = sc.nextLine();

                    PreparedStatement ps = con.prepareStatement(
                        "UPDATE students SET name = ?, course = ? WHERE id = ?"
                    );

                    ps.setString(1, name);
                    ps.setString(2, course);
                    ps.setInt(3, id);

                    System.out.println("Rows updated: " + ps.executeUpdate());
                    ps.close();

                } else if (choice == 4) {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();

                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM students WHERE id = ?"
                    );

                    ps.setInt(1, id);

                    System.out.println("Rows deleted: " + ps.executeUpdate());
                    ps.close();

                } else if (choice == 5) {
                    System.out.println("Program ended.");
                    con.close();
                    sc.close();
                    break;

                } else {
                    System.out.println("Invalid choice.");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}