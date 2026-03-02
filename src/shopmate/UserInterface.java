package shopmate;
import java.util.Scanner;
public class UserInterface {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter user id");
		String userId = sc.nextLine();
		System.out.println("Enter the product name");
		String productName =sc.nextLine();
		System.out.println("Enter quantity");
		int quantity =sc.nextInt();
		System.out.println("Enter price");
		double price =sc.nextDouble();
		sc.nextLine();
		System.out.println("Enter platform name");
		String pName = sc.nextLine();
		if(pName.equalsIgnoreCase("Flipkart")) {
			Flipkart fk = new Flipkart();
			fk.setUserId(userId);
			fk.setProductName(productName);
			fk.setQuantity(quantity);
			fk.setPrice(price);
			double tprice=fk.calculatePrice();
			System.out.println("Flipkart");
			System.out.println("User Id:"+userId);
			System.out.println("ProductName:"+productName);
			System.out.println("Quantity:"+quantity);
			System.out.println("Total price:"+tprice);
			System.out.println("You have earned "+(int) fk.getSuperCoins()+"super coins");
		}else if(pName.equalsIgnoreCase("Amazon")) {
			Amazon a = new Amazon();
			a.setUserId(userId);
			a.setProductName(productName);
			a.setQuantity(quantity);
			a.setPrice(price);
			double tprice = a.calculatePrice();
			System.out.println("Amazon");
			System.out.println("User Id:"+userId);
			System.out.println("ProductName:"+productName);
			System.out.println("Quantity:"+quantity);
			System.out.println("Total price:"+tprice);
			System.out.println( a.getSubscription());
		} else {
			System.out.println("Invalid platform name");
		}

    sc.close();

	}

}
