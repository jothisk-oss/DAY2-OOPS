package inheritance_examples;

public class singleinheritanceexample {

	public static void main(String[] args) {
		BankServiceV2 obj = new BankServiceV2();
		obj.deposit(12345L, 5000.00f);
		obj.withdraw(12345L, 1000.00f);
		obj.printRecipt();
		obj.applyForPersonalLoan(0, 0, 0);
		obj.updateAadharNumber();
	}

}
