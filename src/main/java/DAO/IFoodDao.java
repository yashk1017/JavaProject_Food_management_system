package DAO;

import java.util.List;

import pojo.Food;

public interface IFoodDao {
	
	  List<Food> getFoodByType(String type);
}
