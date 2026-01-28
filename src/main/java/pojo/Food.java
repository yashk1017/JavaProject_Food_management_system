package pojo;

public class Food {

	private String dish_name;
	private String type;
	private double price;
	@Override
	public String toString() {
		return "Food [dish_name=" + dish_name + ", type=" + type + ", price=" + price + "]";
	}
	public Food() {
		
	}
	public Food(String dish_name, String type, double price) {
		super();
		this.dish_name = dish_name;
		this.type = type;
		this.price = price;
	}
	public String getDish_name() {
		return dish_name;
	}
	public void setDish_name(String dish_name) {
		this.dish_name = dish_name;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
}
