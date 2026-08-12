package inheritance_examples;

public class NetBankingService extends PaymentService {
	void payWithBanking(long cusId,long mobile) {
		super.sendOTP(mobile);
		System.out.println("purchased with Netbanking+cusId");
	}

}
