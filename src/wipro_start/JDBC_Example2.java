package wipro_start;

import java.sql.*;

public class JDBC_Example2 {

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee_db",
                    "root",
                    "Harthik@2002"
            );

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM employee");

            // ----- metadata -----
            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            // print column headers
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(meta.getColumnName(i) + " | ");
            }
            System.out.println();

            // print rows
            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getObject(i) + " | ");
                }
                System.out.println();
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

