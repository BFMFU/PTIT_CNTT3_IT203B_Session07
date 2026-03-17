package bai6.factory;

import bai6.discount.DiscountStrategy;
import bai6.notification.NotificationService;
import bai6.payment.PaymentMethod;

public interface SalesChannelFactory {

	DiscountStrategy createDiscount();

	PaymentMethod createPayment();

	NotificationService createNotification();
}
