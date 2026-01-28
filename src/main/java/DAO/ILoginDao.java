package DAO;

import java.sql.SQLException;

import pojo.Users;

public interface ILoginDao {
	Users validateUsers(String username,String password) throws SQLException;
}
