package excersise;

class Person {
	Person(){
		System.out.println("Name : AATHIRAI");
	}	
	}
class Employee extends Person{
	Employee(){
		super();
		System.out.println("Salary : 25000");
	}
}
class Manager extends Employee{
	Manager(){
		super();
		System.out.println("Department : QEA");
	}
}


