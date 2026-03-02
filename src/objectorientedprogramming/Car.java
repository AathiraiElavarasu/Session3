package objectorientedprogramming;

public interface Car {
	void price();
	default void speed() {
		System.out.println("The speed of car is 120km/hr");
	}

}
