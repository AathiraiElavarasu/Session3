package quiz5;
class Baase{
	static void staticMethod() {
		System.out.println("Class X");
	}
}

public class Drived extends Baase{
	static void staticMethod() {
		System.out.println("Class Y");
	}
	public static void main(String args[]) {
		Baase.staticMethod();
	}

}
