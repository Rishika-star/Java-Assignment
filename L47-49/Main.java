
import java.sql.*;
import java.util.Scanner;
import java.math.BigDecimal;

public class Main {

    static final String URL =
            "jdbc:mysql://localhost:3306/student_db";

    static final String USER = "root";
    static final String PASSWORD = "YOUR_PASSWORD";

    // Money Transfer Method
    public static void transferMoney(
            Connection con,
            int fromAccount,
            int toAccount,
            BigDecimal amount
    ) {

        try {

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new SQLException("Amount must be greater than zero.");
            }

            if (fromAccount == toAccount) {
                throw new SQLException("Source and destination must be different.");
            }

            // Disable auto-commit
            con.setAutoCommit(false);

            try {

                // STEP 1: Deduct money from sender
                String debitSQL =
                    "UPDATE Accounts SET balance = balance - ? " +
                    "WHERE account_id = ? AND balance >= ?";

                try (PreparedStatement ps =
                         con.prepareStatement(debitSQL)) {

                    ps.setBigDecimal(1, amount);
                    ps.setInt(2, fromAccount);
                    ps.setBigDecimal(3, amount);

                    int rows = ps.executeUpdate();

                    if (rows != 1) {
                        throw new SQLException(
                            "Sender account not found or insufficient balance."
                        );
                    }
                }

                System.out.println("Amount deducted from sender account.");

                // STEP 2: Add money to receiver
                String creditSQL =
                    "UPDATE Accounts SET balance = balance + ? " +
                    "WHERE account_id = ?";

                try (PreparedStatement ps =
                         con.prepareStatement(creditSQL)) {

                    ps.setBigDecimal(1, amount);
                    ps.setInt(2, toAccount);

                    int rows = ps.executeUpdate();

                    if (rows != 1) {
                        throw new SQLException(
                            "Receiver account not found."
                        );
                    }
                }

                System.out.println("Amount added to receiver account.");

                // Both operations successful
                con.commit();

                System.out.println("\nTransaction Successful!");
                System.out.println("Transaction Committed.");

            } catch (SQLException e) {

                // If any operation fails, undo all changes
                con.rollback();

                System.out.println("\nTransaction Failed!");
                System.out.println("Transaction Rolled Back.");

                System.out.println("SQL State: " + e.getSQLState());
                System.out.println("Error Code: " + e.getErrorCode());
                System.out.println("Error Message: " + e.getMessage());

            } finally {

                // Restore auto-commit
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {

            System.out.println("Transaction Setup Error: " + e.getMessage());
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
        }
    }

    // Display Account Balances
    public static void displayAccounts(Connection con)
            throws SQLException {

        String sql = "SELECT * FROM Accounts";

        try (
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {

            System.out.println("\n===== ACCOUNT DETAILS =====");

            while (rs.next()) {

                System.out.println(
                    "Account ID: " + rs.getInt("account_id") +
                    " | Name: " + rs.getString("holder_name") +
                    " | Balance: " + rs.getBigDecimal("balance")
                );
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try (
            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            )
        ) {

            System.out.println("Database Connected Successfully!");

            displayAccounts(con);

            System.out.print("\nEnter Sender Account ID: ");
            int from = sc.nextInt();

            System.out.print("Enter Receiver Account ID: ");
            int to = sc.nextInt();

            System.out.print("Enter Transfer Amount: ");
            BigDecimal amount = sc.nextBigDecimal();

            transferMoney(con, from, to, amount);

            displayAccounts(con);

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());

        } finally {

            sc.close();
        }
    }
}
