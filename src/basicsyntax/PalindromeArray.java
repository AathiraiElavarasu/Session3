package basicsyntax;
import java.util.Scanner;
public class PalindromeArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size = sc.nextInt();
		if(size<=0) {
			System.out.println(size+"is an invalid array");
			return;
		}
		int[] arr = new int[size];
		System.out.println("Enter the elements of the array");
		for(int i = 0; i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int[] nonZero = new int[size];
		int count = 0;
		for(int i = 0; i<size; i++) {
			if(arr[i]!=0) {
				nonZero[count++]=arr[i];
			}
		}
		boolean isPalindrome = true;
		for(int i = 0; i<count/2; i++) {
			if(nonZero[i]!=nonZero[count - 1 - i]) {
				isPalindrome = false;
				break;
			}
		}
		if(isPalindrome) {
			for(int i =0; i<count;i++) {
				System.out.print(nonZero[i]+" ");
			}
			System.out.print("is a palindrome array");
		} else {
			for(int i =0;i<size;i++) {
				System.out.print(arr[i]+" ");
			}
			System.out.print("is not a palindrome array");
		}
		sc.close();

}
}