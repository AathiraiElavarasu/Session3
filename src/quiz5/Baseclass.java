package quiz5;

public class Baseclass {
	public static void main(String args[]) {
		String s = new String("HelloWorld");
		Class strClass = s.getClass();
		System.out.println("Base class of String:"+ strClass.getSuperclass());
	}

}
