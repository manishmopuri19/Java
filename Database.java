import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.*;

public class Database{
    public static void main(String[] args) {
        String serverName = "LAPTOP-KHQQB53B\\MANISH"; // Your PC's SQL instance
        String databaseName = "Bus"; // Change this
        String url = "jdbc:sqlserver://" + serverName +
                     ";databaseName=" + databaseName +
                     ";encrypt=true;trustServerCertificate=true;integratedSecurity=true";

        try {
            Connection conn = DriverManager.getConnection(url);
            System.out.println("✅ Connected to SQL Server successfully!");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT name FROM sys.databases");

            while (rs.next()) {
                System.out.println("📦 Database: " + rs.getString("name"));
            }

            conn.close();
        } catch (SQLException e) {
            System.out.println("❌ Connection failed.");
            e.printStackTrace();
        }
    }
}
