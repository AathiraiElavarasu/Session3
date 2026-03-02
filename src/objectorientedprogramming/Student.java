package objectorientedprogramming;

public class Student {
	static int studentCount = 0;
	String name;
	Student(String name){
		this.name= name;	
		studentCount++; }
	static void displayCount() {
		System.out.println("The number of students "+studentCount);
	}
	void displayName() {
		System.out.println("The name of the student is "+name);
	}

}
