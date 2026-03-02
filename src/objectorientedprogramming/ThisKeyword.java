package objectorientedprogramming;

public class ThisKeyword {
	String name;
	int age;
	ThisKeyword(String name, int age){
		this.name = name;
		this.age = age;
	}
	void display() {
		System.out.println("Name: "+this.name);
		System.out.println("Age: "+this.age);
	}
	ThisKeyword getThisKeyword() {
		return this;
	}
	ThisKeyword(){
		this("Unknown",0);
	}

}
