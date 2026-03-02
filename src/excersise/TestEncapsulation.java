package excersise;

public class TestEncapsulation {

	public static void main(String[] args) {
		StudentMarks marks = new StudentMarks();
		marks.exammarks(89);
		System.out.println("Score:"+marks.getMarks());
		

	}

}
