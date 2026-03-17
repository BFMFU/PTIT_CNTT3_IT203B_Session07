package bai6.payment;

public class CreditCardPayment implements PaymentMethod {

	@Override
	public void pay(double amount) {
		System.out.println("Xử lý thanh toán thẻ tín dụng qua cổng online");
	}
}