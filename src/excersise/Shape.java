package excersise;

public class Shape {
	void draw() {
		System.out.println("Shapes");
		
	}

}
class Circle extends Shape{
	@Override
	void draw() {
		System.out.println("Circle");
	}
}
class Rectangle extends Shape{
	@Override
	void draw() {
		System.out.println("Rectangle");
	}
}