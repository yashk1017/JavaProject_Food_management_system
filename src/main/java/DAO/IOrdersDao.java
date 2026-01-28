package DAO;

import java.sql.SQLException;

import pojo.Orders;

public interface IOrdersDao {

	    int placeOrder(Orders order) throws SQLException;
//	    int placeOrder(String username, List<Orders> items) throws SQLException;
	}

