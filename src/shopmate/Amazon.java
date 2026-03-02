package shopmate;

public class Amazon extends OnlineShopping {
	private String subscription;
	public Amazon(String userId, String productName, int quantity, double price, String subscription) {
		super(userId, productName,quantity,price);
		this.subscription = subscription;
	}
	public Amazon() {
       
	}
	public String getSubscription() {
		return subscription;
	}
	public void setSubscription(String subscription ) {
		this.subscription = subscription;
	}
	public double calculatePrice() {
		double totalPrice = getQuantity()*getPrice();
		if(totalPrice>=2000) {
			subscription = "Congrats, you have got 1 month free subscription";
		} else {
			subscription =  "Not eligible for subscription";
		}
		if(getQuantity() <=0||getPrice()<=0) {
			subscription = "No subscription";
		}
		return totalPrice;
	}

}
