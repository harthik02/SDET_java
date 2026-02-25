package wipro_start;

import java.sql.*;

public class JDBC_Example {
 
public static void main(String[] args)
{
	
try {
	
Class.forName("com.mysql.cj.jdbc.Driver"); // is a static method of the Class class used to load a class dynamically at runtime.
	   
Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db", "root", "Harthik@2002");
 
Statement stmt=con.createStatement();
 
ResultSet rs=stmt.executeQuery(" select * from employee");
 
while (rs.next())
{
	int id = rs.getInt("Employee_ID");
    String firstName = rs.getString("First_Name");
    String lastName = rs.getString("Last_Name");
    String gender = rs.getString("Gender");
    int age = rs.getInt("Age");
    String address = rs.getString("Address");
    String mobile = rs.getString("Mobile_Number");
    String dept = rs.getString("Dept");
    int salary = rs.getInt("Salary");

    System.out.println(
            id + " | " +
            firstName + " | " +
            lastName + " | " +
            gender + " | " +
            age + " | " +
            address + " | " +
            mobile + " | " +
            dept + " | " +
            salary);
    
}
con.close();
}
	catch (Exception e)
   {
		System.out.println(e);
   }
}
 
}
