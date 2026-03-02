package basicsyntax;

import java.util.*;

public class UserInterface {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		HotelManager hm= new HotelManager();
		System.out.println("Enter the number of hotels to be added");
		int n= sc.nextInt();
		sc.nextLine();
		System.out.println("Enter hotel details (name : rating)");
		for(int i=0;i<n;i++) {
			String s=sc.nextLine();
			hm.addHotelDetails(s);
		}
		System.out.println("Enter the minimum rating");
		double minRating= sc.nextDouble();
		List<String> res = hm.getHotelsByRating(minRating);
		if(res.isEmpty()) {
			System.out.println("No hotels were found with minimum rating of "+minRating);
			return;
		}
		System.out.println("Hotels with a rating of at least "+minRating+":");
		for(String i:res) {
			System.out.println(i);
		}
	}
}

