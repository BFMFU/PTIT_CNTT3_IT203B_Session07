package bai6.payment;

public class CashPayment implements PaymentMethod {

	@Override
	public void pay(double amount) {
		System.out.println("Thanh toán tiền mặt tại quầy");
	}
}