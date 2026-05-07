package com.placement.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection - JDBC Component
 * Demonstrates: JDBC DriverManager, Connection management
 */
public class DatabaseConnection {

    // JDBC URL Components - String Handling demonstrated here
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB_NAME = "placement_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "PUNEE13@work"; // Change to your MySQL password

    // String concatenation to build JDBC URL
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private static Connection connection = null;

    /**
     * Returns a singleton JDBC Connection
     * JDBC Component: DriverManager.getConnection()
     */
    public static Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                // Load MySQL JDBC Driver (Java Collections: Class.forName uses internal hashtable)
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("Database connected successfully!");
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. Add mysql-connector-java.jar to build path.\n" + e.getMessage());
        }
        return connection;
    }

    /**
     * Close the connection safely
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}
