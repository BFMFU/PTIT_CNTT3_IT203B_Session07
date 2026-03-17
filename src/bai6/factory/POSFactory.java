package bai6.factory;

import bai6.discount.DiscountStrategy;
import bai6.discount.MemberPOSDiscount;
import bai6.notification.NotificationService;
import bai6.notification.PrintNotification;
import bai6.payment.CashPayment;
import bai6.payment.PaymentMethod;

public class POSFactory implements SalesChannelFactory {

	@Override
	public DiscountStrategy createDiscount() {
		return new MemberPOSDiscount();
	}

	@Override
	public PaymentMethod createPayment() {
		return new CashPayment();
	}

	@Override
	public NotificationService createNotification() {
		return new PrintNotification();
	}
}