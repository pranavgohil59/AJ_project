package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Database connection details - update password and user if necessary
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Pranav@2005"; // Change this to your workbench root password

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Register MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Open a connection
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("Where is your MySQL JDBC Driver?");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection Failed! Check output console");
            e.printStackTrace();
        }
        return conn;
    }
}
