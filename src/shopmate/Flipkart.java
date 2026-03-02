package shopmate;

public class Flipkart extends OnlineShopping {
	private double superCoins;
	
	public Flipkart(String userId, String productName, int quantity,double price ,double superCoins) {
		super(userId, productName, quantity, price);
		this.superCoins = superCoins;
	}
	public Flipkart() {
		
	}
	public double getSuperCoins() {
		return superCoins;
	}
	public void setSuperCoins(double superCoins ) {
		this.superCoins = superCoins;
	}
	public double calculatePrice() {
		double totalPrice = getQuantity() * getPrice();
		if(totalPrice>2000) {
			superCoins = totalPrice - 2000;
		} else {
			superCoins = 0;
		}
		if (getQuantity()==0||getPrice() ==0) {
			superCoins = 0;
		}
		return totalPrice;
	}

}
