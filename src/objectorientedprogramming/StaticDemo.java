package objectorientedprogramming;

public class StaticDemo {

	public static void main(String[] args) {
		Student s1 =new Student ("Alice");
		Student s2 =new Student ("Varun");
		Student s3 =new Student ("Ani");
		Student.displayCount();
		s1.displayName();
		s2.displayName();
		s3.displayName();
		

	}

}
