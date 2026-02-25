package wipro_start;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertData {

    public static void main(String[] args) {

        try {
            String url = "jdbc:mysql://localhost:3306/testdb?useSSL=false&allowPublicKeyRetrieval=true";
            String username = "root";
            String password = "Harthik@2002";

            Connection con = DriverManager.getConnection(url, username, password);

            Statement st = con.createStatement();

            String sql = "INSERT INTO students(name, age) VALUES('Harthik', 21)";
            st.executeUpdate(sql);

            System.out.println("Data inserted successfully!");

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
