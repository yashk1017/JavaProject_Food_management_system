package DAO;

import static Utility.DBUtility.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import pojo.Orders;

public class OrdersDaoImpl implements IOrdersDao {

    private Connection con;
    private PreparedStatement pst;
    private PreparedStatement pst1;
  


    public OrdersDaoImpl() throws ClassNotFoundException, SQLException {
        con = getConnection();
        String sql = "INSERT INTO orders(username,dish_name,price) VALUES(?,?,?)";
        pst = con.prepareStatement(sql);
        
  
     
        String sql1 = "select LAST_INSERT_ID()";
        pst1 = con.prepareStatement(sql1);

    }



@Override
    public int placeOrder(Orders order) throws SQLException {
	 pst.setString(1, order.getUsername());
	    pst.setString(2, order.getDishName());
	    pst.setDouble(3, order.getPrice());

	    int count = pst.executeUpdate();

	    if (count == 1) {
            try (ResultSet rs = pst1.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
	    return 0;
    }
}
