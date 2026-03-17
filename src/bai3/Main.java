package bai3;

import bai3.payment.CODPayment;
import bai3.payment.CreditCardPayment;
import bai3.payment.MomoPayment;
import bai3.payment.PaymentProcessor;

public class Main {

	public static void main(String[] args) {

		PaymentProcessor codProcessor =
				new PaymentProcessor(new CODPayment());
		codProcessor.process(500000);

		PaymentProcessor cardProcessor =
				new PaymentProcessor(new CreditCardPayment());
		cardProcessor.process(1000000);

		PaymentProcessor momoProcessor =
				new PaymentProcessor(new MomoPayment());
		momoProcessor.process(750000);

		PaymentProcessor testLSP =
				new PaymentProcessor(new MomoPayment());
		testLSP.process(1000000);
	}
}
