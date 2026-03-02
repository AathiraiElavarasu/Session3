package shopmate;

public abstract class OnlineShopping {
	private String userId;
	private String productName;
	private int quantity;
	private double price;
	public OnlineShopping(String userId, String productName, int quantity, double price) {
		this.userId = userId;
		this.productName = productName;
		this.quantity = quantity;
		this.price = price;
	}
	public OnlineShopping() {
		
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public abstract double calculatePrice();

}
