package wipro_start;


import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {

    public static void main(String[] args) {

        try {
            String url = "jdbc:mysql://localhost:3306/testdb?useSSL=false&allowPublicKeyRetrieval=true";
            String username = "root";
            String password = "Harthik@2002";

            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("✅ Connected to MySQL successfully!");

            con.close();
        }
        catch(Exception e) {
            System.out.println("❌ Connection Failed");
            e.printStackTrace();
        }
    }
}
