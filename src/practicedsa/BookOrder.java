package practicedsa;
import java.util.List;
import java.util.ArrayList;
public class BookOrder {
	private List<Book> bookList = new ArrayList<>();
	private double discount;
	public List<Book> getBookList(){
		return bookList;
	}
	public void setBookList(List<Book>bookList) {
		this.bookList = bookList;
	}
	public double getDiscount() {
		return discount;
	}
	public void setDiscount(double discount) {
		this.discount = discount;
	}
	public void bookBooking(Book bookObject[]) {
		for(Book b: bookObject) {
			if(b!=null) {
				bookList.add(b);
			}
			
		}
	}


