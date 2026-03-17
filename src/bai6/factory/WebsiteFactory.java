package bai6.factory;

import bai6.discount.DiscountStrategy;
import bai6.discount.WebsiteDiscount;
import bai6.notification.EmailNotification;
import bai6.notification.NotificationService;
import bai6.payment.CreditCardPayment;
import bai6.payment.PaymentMethod;

public class WebsiteFactory implements SalesChannelFactory {

	@Override
	public DiscountStrategy createDiscount() {
		return new WebsiteDiscount();
	}

	@Override
	public PaymentMethod createPayment() {
		return new CreditCardPayment();
	}

	@Override
	public NotificationService createNotification() {
		return new EmailNotification();
	}
}
