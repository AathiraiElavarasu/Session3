package objectorientedprogramming;

public class TestConstructor {

	public static void main(String[] args) {
		Constructor s1 = new Constructor("Alice",20);
		s1.display();
		Constructor s2 = new Constructor();
		s2.display();
		Constructor s3 = new Constructor(s1);
		s3.display();

	}

}
