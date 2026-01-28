package DAO;

import static Utility.DBUtility.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import pojo.Food;
public class VegDaoImpl implements IFoodDao {
	private Connection con;
	private PreparedStatement pst2;
	
	public VegDaoImpl() throws ClassNotFoundException, SQLException {
		con=getConnection();
		String sql1="SELECT dish_name, type, price FROM food WHERE type=?";
		pst2=con.prepareStatement(sql1);
		
	}

	@Override
	public List<Food> getFoodByType(String type) {
		 List<Food> list = new ArrayList<>();
		try {
			pst2.setString(1, type);
			ResultSet rs=pst2.executeQuery();
			 while (rs.next()) {
	                Food f = new Food();
	                f.setDish_name(rs.getString("dish_name"));
	                f.setType(rs.getString("type"));
	                f.setPrice(rs.getDouble("price"));
	                list.add(f);
	            }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	public Food getFoodByName(String dishName)
	        throws ClassNotFoundException, SQLException {

	    Connection con = getConnection();

	    String sql = "SELECT dish_name, type, price FROM food WHERE dish_name = ?";
	    PreparedStatement ps = con.prepareStatement(sql);
	    ps.setString(1, dishName);

	    ResultSet rs = ps.executeQuery();

	    Food food = null;

	    if (rs.next()) {
	        food = new Food();
	        food.setDish_name(rs.getString("dish_name"));
	        food.setType(rs.getString("type"));
	        food.setPrice(rs.getDouble("price"));
	    }

	    

	    return food;
	}


}
