package objectorientedprogramming;

public class Constructor {
	String name;
	int age;
	Constructor(){
		name = "Unknown";
		age = 0;
		System.out.println("Default constructor called");
	}
	Constructor(String n, int a ){
		name = n;
		age = a;
		System.out.println("Parameterized constructor called");
	}
	Constructor(Constructor c){
		name = c.name;
		age = c.age;
		System.out.println("Copy constructor called");
	}
	void display() {
		System.out.println("Name: "+name+" ,Age: "+age);
	}

}
