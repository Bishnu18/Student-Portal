package portal;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getConn()
	{
	Connection con=null;

	try{
	Class.forName("com.mysql.cj.jdbc.Driver");

	con=DriverManager.getConnection(
	"jdbc:mysql://localhost:3306/Student_portal",
	"root",
	"root");

	}catch(Exception e){
	e.printStackTrace();
	}

	return con;
	}

}
