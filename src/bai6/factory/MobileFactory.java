package bai6.factory;

import bai6.discount.DiscountStrategy;
import bai6.discount.FirstTimeMobileDiscount;
import bai6.notification.NotificationService;
import bai6.notification.PushNotification;
import bai6.payment.MomoPayment;
import bai6.payment.PaymentMethod;

public class MobileFactory implements SalesChannelFactory {

	@Override
	public DiscountStrategy createDiscount() {
		return new FirstTimeMobileDiscount();
	}

	@Override
	public PaymentMethod createPayment() {
		return new MomoPayment();
	}

	@Override
	public NotificationService createNotification() {
		return new PushNotification();
	}
}
