
public class TestBalance {

	public static void main(String[] args) {
		BankAccount bankAccount = new BankAccount();
		double deposit = 4000;
		double withdraw = 600;
		bankAccount.deposit(deposit);
		bankAccount.withdraw(withdraw);
		System.out.println("Your Acct Balance = " + bankAccount.getBalance());
	}

}
