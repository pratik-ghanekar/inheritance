package inheritance;

class paymentsystem {
	public void payment() {
		System.out.println("payment process is");
	}
}
class UPIpayment extends paymentsystem{
	public void upi() {
		System.out.println("the upi payment");
	}
}
public class payment{
	public static void main(String[] args) {
		UPIpayment p1 = new UPIpayment();
		p1.payment();
		p1.upi();
	}
}