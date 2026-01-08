import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class AlterTable {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bsnepal-data";
        String user = "root";
        String password = "";
        String alterTableSQL = "ALTER TABLE students ADD COLUMN email VARCHAR(100);";
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {
            // Alter the table to add a new column
            stmt.execute(alterTableSQL);
            System.out.println("Table 'students' altered successfully. 'email' column added.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
