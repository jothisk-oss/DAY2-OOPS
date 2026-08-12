
package inheritance_examples;

public class CreditCardService extends PaymentService {

    	void payWithCreditCard(long mobile,long cardNo) {
    		super.sendOTP(mobile);
            System.out.println("purchased with credit card "+cardNo);
    	}
        
    }
