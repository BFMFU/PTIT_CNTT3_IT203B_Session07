package bai5.payment;
public class MomoPayment implements PaymentMethod {

	@Override
	public void pay(double amount) {
		System.out.println("Thanh toán bằng MoMo: " + amount);
	}
}