package bai6.payment;

public class MomoPayment implements PaymentMethod {

	@Override
	public void pay(double amount) {
		System.out.println("Xử lý thanh toán MoMo tích hợp");
	}
}