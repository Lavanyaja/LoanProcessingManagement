package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // ── Change these 3 values to match your MySQL setup ──
    private static final String URL      =
        "jdbc:mysql://localhost:3306/loan_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";
    // ─────────────────────────────────────────────────────

    private static Connection connection = null;

    // Returns a single shared connection (Singleton pattern)
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Load the MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Open the connection
                connection = DriverManager.getConnection(
                                URL, USERNAME, PASSWORD);

                System.out.println(
                    "  [DB] Connected to MySQL successfully.");
            }
        } catch (ClassNotFoundException e) {
            System.out.println(
                "  [ERROR] MySQL Driver not found. " +
                "Add the JAR to Build Path.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println(
                "  [ERROR] Cannot connect to database. " +
                "Check URL/username/password.");
            e.printStackTrace();
        }
        return connection;
    }

    // Call this when the application exits
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("  [DB] Connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
