import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertItems {
    public static void main(String[] args) {
        // Database connection URL, username, and password
        String url = "jdbc:mysql://localhost:3306/javabs"; // Shop is the database
        String user = "root"; // Database username
        String password = ""; // Database password
        
        // SQL query to insert records
        String insertQuery = "INSERT INTO Item (ItemID, Name, UnitPrice, Units, ExpiryDate) VALUES (?, ?, ?, ?, ?)";

        try {
            // Establish the database connection
            Connection conn = DriverManager.getConnection(url, "root", "");

            // Create a PreparedStatement to execute the SQL query
            PreparedStatement pstmt = conn.prepareStatement(insertQuery);

            // Inserting first record
            pstmt.setInt(1, 101);
            pstmt.setString(2, "ItemA");
            pstmt.setDouble(3, 10.5);
            pstmt.setInt(4, 20);
            pstmt.setDate(5, java.sql.Date.valueOf("2025-01-01"));
            pstmt.executeUpdate();

            // Inserting second record
            pstmt.setInt(1, 102);
            pstmt.setString(2, "ItemB");
            pstmt.setDouble(3, 12.0);
            pstmt.setInt(4, 15);
            pstmt.setDate(5, java.sql.Date.valueOf("2025-03-10"));
            pstmt.executeUpdate();

            // Inserting third record
            pstmt.setInt(1, 103);
            pstmt.setString(2, "ItemC");
            pstmt.setDouble(3, 8.75);
            pstmt.setInt(4, 30);
            pstmt.setDate(5, java.sql.Date.valueOf("2025-06-15"));
            pstmt.executeUpdate();

            // Close the PreparedStatement and connection
            pstmt.close();
            conn.close();

            System.out.println("Records inserted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
