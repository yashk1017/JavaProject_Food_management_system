package Utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBUtility {
	
	 private static Connection con;
	 public static Connection getConnection() throws SQLException, ClassNotFoundException
	 {
		 Class.forName("com.mysql.cj.jdbc.Driver");
	  if(con == null)
	  {
	   con = DriverManager.getConnection("jdbc:mysql://localhost:3306/food_management","root","root");
	  }
	  return con;
	 }

	}

