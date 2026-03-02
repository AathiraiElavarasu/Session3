package basicsyntax;
import java.util.*;
public class HotelManager{
	private List<String> hotelList = new ArrayList<>();
	public void addHotelDetails(String hotelDetails) {
		hotelList.add(hotelDetails);
	}
	public List<String>getHotelsByRating(double minRating){
		List<String> res = new ArrayList<>();
		for(String i:hotelList) {
			String[] sar = i.split(":");
			String s = sar[0];
			double rating = Double.parseDouble(sar[1]);
			if(rating>=minRating) {
				res.add(s);
			}
		}
		return res;
	}
}