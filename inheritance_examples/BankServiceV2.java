package inheritance_examples;

public class BankServiceV2 extends BankServiceV1 {
	void updateAccountDetails() {
		System.out.println("Account details updated");
	}
	void updateAadharNumber() {
		System.out.println("Aadhar No updated");
	}
	void  applyForPersonalLoan(long accNo,float loanAmount,int tenure) {
		System.out.println("your loan application is processing..");
	}

}
