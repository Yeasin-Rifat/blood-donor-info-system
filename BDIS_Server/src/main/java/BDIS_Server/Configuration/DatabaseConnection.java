package BDIS_Server.Configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String jdbcUrl = "jdbc:postgresql://localhost:5432/blood_bank_db";
    private static final String username = "postgres";
    private static final String password = "12345";

    static {
        try {
            Class.forName("org.postgresql.Driver"); // Driver load only once
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL JDBC Driver not found!", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
        System.out.println("✅ Database connection successfully running....");
        return connection;
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}