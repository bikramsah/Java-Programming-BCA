import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bsnepal-data";
        String user = "root";
        String password = "";
        String insertSQL = "INSERT INTO students (name, age) VALUES ('John Doe', 22);";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {
            // Insert data
            stmt.executeUpdate(insertSQL);
            System.out.println("Data inserted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
