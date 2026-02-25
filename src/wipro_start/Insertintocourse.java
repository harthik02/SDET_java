package wipro_start;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insertintocourse {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url= "jdbc:mysql://localhost:3306/employee_db";
		String name = "root";
		String password="Harthik@2002";
		
		String sql = "INSERT INTO COURSES(id,title,duration) VALUES (?,?,?)";
		try (
				Connection con = DriverManager.getConnection(url, name, password);
				PreparedStatement pr= con.prepareStatement(sql);
				){
			pr.setInt(1, 101);
			pr.setString(2, "Java");
			pr.setInt(3, 45);
			
			pr.executeUpdate();
			System.out.println("Course added successfully");
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
