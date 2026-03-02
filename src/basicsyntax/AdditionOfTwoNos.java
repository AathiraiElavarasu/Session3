package basicsyntax;
import java.util.Scanner;
public class AdditionOfTwoNos {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("---ADDITION OF TWO NUMBERS---");
		double a = getValidNumber (sc,"Enter the first number");// gets the first input from the user
		double b = getValidNumber(sc,"Enter the second number");// gets the second input from the user
		double c = a + b;//logic of addition
		if(c==(int)c) {
			System.out.println("The sum is:"+(int)c);//output if the value is integer
		} else { 
			System.out.println("The sum is: " +c);//output if the value is double
		}
		sc.close();
	}

private static double getValidNumber(Scanner sc, String message) { 
	while (true) { 
		System.out.print(message);
	if (sc.hasNextDouble()) { 
		return sc.nextDouble(); // valid number 
}

	else { 
		System.out.println("Invalid input! Please enter a numeric value."); 
        sc.next(); // discard invalid input 
} 
}
}

}


