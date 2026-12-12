import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionManagementDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/java_lab";
        String username = "root";
        String password = "Rishika@2311";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            con.setAutoCommit(false);

            PreparedStatement ps1 = con.prepareStatement(
                "UPDATE students SET course = ? WHERE id = ?"
            );

            ps1.setString(1, "CSE AI/ML");
            ps1.setInt(2, 1);
            ps1.executeUpdate();

            con.commit();
            System.out.println("Transaction committed successfully.");

            PreparedStatement ps2 = con.prepareStatement(
                "UPDATE students SET course = ? WHERE id = ?"
            );

            ps2.setString(1, "Temporary Course");
            ps2.setInt(2, 1);
            ps2.executeUpdate();

            System.out.println("Temporary update performed.");

            con.rollback();
            System.out.println("Transaction rolled back successfully.");

            PreparedStatement ps3 = con.prepareStatement(
                "SELECT * FROM students WHERE id = ?"
            );

            ps3.setInt(1, 1);
            ResultSet rs = ps3.executeQuery();

            if (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
            }

            rs.close();
            ps1.close();
            ps2.close();
            ps3.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            System.out.println("SQL State: " + e.getSQLState());
        }
    }
}