import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/javalab";
        String user = "root";
        String password = "";
        String createTableSQL = "CREATE TABLE IF NOT EXISTS students (" +
                                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                                "name VARCHAR(100), " +
                                "age INT);";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {
            // Create the table
            stmt.execute(createTableSQL);
            System.out.println("Table 'students' created successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
