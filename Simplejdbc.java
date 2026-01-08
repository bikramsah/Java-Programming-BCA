import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

public class Simplejdbc {
    public static void main(String[] args) {
        try {
            // Load the JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish a connection
            String url = "jdbc:mysql://localhost:3306/test";
            Connection connection = DriverManager.getConnection(url, "username", "password");

            // Create a statement
            Statement st = connection.createStatement();

            // Execute a statement
            ResultSet rs = st.executeQuery("SELECT * FROM Employee");
            while (rs.next()) {
                int id = rs.getInt("E_ID");
                String name = rs.getString("E_Name");
                String address = rs.getString("E_Address");
                Date dob = rs.getDate("DOB");
                System.out.println(id + "\t" + name + "\t" + address + "\t" + dob);
            }
            rs.close();
            st.close();
            connection.close();
        } catch (SQLException sqlExcep) {
            System.out.println("Error: " + sqlExcep.getMessage());
        } catch (ClassNotFoundException cnfExcep) {
            System.out.println("Error: " + cnfExcep.getMessage());
        }
    }
}
