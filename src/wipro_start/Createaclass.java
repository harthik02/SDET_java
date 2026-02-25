package wipro_start;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
public class Createaclass {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url= "jdbc:mysql://localhost:3306/employee_db";
		String name = "root";
		String password="Harthik@2002";
		
		String sql = "create table if not exists courses("+ "ID INT PRIMARY KEY," + "title VARCHAR(50)," + "duration INT"+")";
		try (
			Connection con = DriverManager.getConnection(url, name, password);
				Statement stmt = con.createStatement();
				){
			  stmt.executeUpdate(sql);
	            System.out.println("Table 'courses' created or already exists.");
		} 
		catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
