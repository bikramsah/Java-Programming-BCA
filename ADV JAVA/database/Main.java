import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

public class Main {
    public static void main(String[] args) {

        String url = "//localhost:3306/jdbc";
        String username = "root";
        String password = "";

        try {
            // Load the JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish a connection

            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("connection successful");

            Statement statement = conn.createStatement();
            ResultSet resultset = statement.executeQuery("select * from student");
            while(resultset.next()){
                System.out.println(resultset.getInt(1) + " " + resultset.getString(2)+ " " + resultset.getInt(3));
            }


            conn.close();

        } catch (Exception ex) {
            System.out.println(ex);
        }

    }
}