package bai5.payment;

public class VNPayPayment implements PaymentMethod {

	@Override
	public void pay(double amount) {
		System.out.println("Thanh toán bằng VNPay: " + amount);
	}
}