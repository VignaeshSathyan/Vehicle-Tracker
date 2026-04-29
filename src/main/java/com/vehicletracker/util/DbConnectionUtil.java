package main.java.com.vehicletracker.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnectionUtil {

    private static String URL = "jdbc:mysql://localhost:3306/appdb";
    private static String name = "root";
    private static String pass = "vikyboy";
    public static Connection getConnection() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, name, pass);
            return con ;
        } catch (SQLException e) {
            System.out.println("Error Connecting Database" + e.getMessage());
            return null;
        }
    
    }

}
