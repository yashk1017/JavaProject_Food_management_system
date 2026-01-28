package pojo;

public class Orders {

private int order_id;
private String username;
private String dishName;
private double price;
	    
public Orders(String username, String dishName, double price) {
	super();
	this.username = username;
	this.dishName = dishName;
	this.price = price;
}


		
	    public Orders(String dishName, double price) {
	super();
	this.dishName = dishName;
	this.price = price;
}



		public Orders() {}

	    public Orders(int order_id,String username, String dishName, double price) {
	    	this.order_id=order_id;
	    	this.username = username;
	        this.dishName = dishName;
	        this.price = price;
	    }

	

		public int getorder_id() {
	        return order_id;
	    }
	    public int setorder_id() {
	        return order_id;
	    }
	    
	    public String getUsername() {
	        return username;
	    }

	    public void setUsername(String username) {
	        this.username = username;
	    }

	    public String getDishName() {
	        return dishName;
	    }

	    public void setDishName(String dishName) {
	        this.dishName = dishName;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }
	}


