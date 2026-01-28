package DAO;
import static Utility.DBUtility.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import pojo.Users;

public class UsersDaoImpl implements ILoginDao {
	
	private Connection con;
	private PreparedStatement pst1;
	
	public UsersDaoImpl() throws ClassNotFoundException, SQLException {
		con=getConnection();
		System.out.println("login  dao created");
		String sql="SELECT username, password FROM users WHERE username=? AND password=?";
				 pst1=con.prepareStatement(sql);
	}

	@Override
	public Users validateUsers(String username, String password) throws SQLException {
		pst1.setString(1,username);
		pst1.setString(2, password);
		ResultSet rs=pst1.executeQuery();
		if(rs.next()) {
			return new Users(rs.getString("username"),rs.getString("password"));
		}
		
		
		return null;
	}

}
