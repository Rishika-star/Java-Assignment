
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "YOUR_PASSWORD";

        // try-with-resources
        try (
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            Statement stmt = con.createStatement()
        ) {

            System.out.println("Database connected successfully!");

            // INSERT records
            String insertSQL =
                "INSERT INTO Student (name, course, marks) VALUES " +
                "('Aman', 'B.Tech', 85.5), " +
                "('Priya', 'BCA', 90.0), " +
                "('Rahul', 'B.Tech', 78.5)";

            int rows = stmt.executeUpdate(insertSQL);

            System.out.println(rows + " records inserted.");

            // SELECT records
            String selectSQL = "SELECT * FROM Student";

            try (ResultSet rs = stmt.executeQuery(selectSQL)) {

                System.out.println("\nStudent Records:");

                while (rs.next()) {

                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String course = rs.getString("course");
                    double marks = rs.getDouble("marks");

                    System.out.println(
                        id + " | " + name + " | " +
                        course + " | " + marks
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
