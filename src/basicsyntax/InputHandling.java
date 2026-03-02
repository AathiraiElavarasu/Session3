package basicsyntax;
import java.util.*;
public class InputHandling {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of employee:");
		String name =sc.nextLine();
		System.out.println("Enter the department of employee:");
		String dept = sc.nextLine();
		System.out.println("The employee "+name+" belongs to "+dept);

	}

}
