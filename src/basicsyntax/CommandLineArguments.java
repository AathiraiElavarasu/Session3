package basicsyntax;


public class CommandLineArguments {
	public static void main(String[] args) {
		System.out.println("Enter number of arguments"+args.length);
		for(int i=0;i<args.length;i++) {
			System.out.println("Argument"+i+":"+args[i]);
		}
	}

}
