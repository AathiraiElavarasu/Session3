package quiz5;
class Base{
	int num1;
}
public class Derived extends Base {
	int num2,i,j;
	void display() {
	super.num1 = num2 + 1;
	System.out.println(num2 + " " + num1);
	}
	public static void main(String args[]) {
	Derived obj = new Derived();
	obj.num1 = 1;
	obj.num2 = 2;
	obj.display();
	}

}
