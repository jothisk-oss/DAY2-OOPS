package inheritance_examples;
import java.util.*;

public class HierarchicalExample {
	

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		CreditCardService oc = new CreditCardService();
		NetBankingService nb = new NetBankingService();
		int c = s.nextInt();
		switch( c) {
		case 1:
			oc.payWithCreditCard(123344L, 987765L);
			break;
		case 2:
			nb.payWithBanking(8976L, 3546L);
		}
		
		s.close();	
	}

}
