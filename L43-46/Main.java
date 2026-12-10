
import java.sql.*;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "YOUR_PASSWORD";

        String sql = "SELECT * FROM Student";

        try (
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(sql)
        ) {

            System.out.println("Database Connected Successfully!");

            // RESULTSET METADATA
            ResultSetMetaData rsmd = rs.getMetaData();

            int columnCount = rsmd.getColumnCount();

            System.out.println("\n===== RESULTSET METADATA =====");

            System.out.println("Total Columns: " + columnCount);

            for (int i = 1; i <= columnCount; i++) {

                System.out.println("\nColumn Number: " + i);

                System.out.println(
                    "Column Name: " + rsmd.getColumnName(i)
                );

                System.out.println(
                    "Column Type: " + rsmd.getColumnTypeName(i)
                );

                System.out.println(
                    "Table Name: " + rsmd.getTableName(i)
                );
            }

            // DATABASE METADATA
            DatabaseMetaData dbmd = con.getMetaData();

            System.out.println("\n===== DATABASE METADATA =====");

            System.out.println(
                "Database Name: " + dbmd.getDatabaseProductName()
            );

            System.out.println(
                "Database Version: " + dbmd.getDatabaseProductVersion()
            );

            System.out.println(
                "Driver Name: " + dbmd.getDriverName()
            );

            System.out.println(
                "Driver Version: " + dbmd.getDriverVersion()
            );

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
