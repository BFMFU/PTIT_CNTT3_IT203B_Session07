package bai3.payment;

import bai3.interfaces.PaymentMethod;

public class PaymentProcessor {

	private PaymentMethod paymentMethod;

	public PaymentProcessor(PaymentMethod paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public void process(double amount) {
		paymentMethod.pay(amount);
	}
}