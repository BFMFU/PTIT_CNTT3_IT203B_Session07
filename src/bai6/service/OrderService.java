package bai6.service;

import bai6.classes.Order;
import bai6.discount.DiscountStrategy;
import bai6.factory.SalesChannelFactory;
import bai6.notification.NotificationService;
import bai6.payment.PaymentMethod;

public class OrderService {

	private SalesChannelFactory factory;

	public OrderService(SalesChannelFactory factory) {
		this.factory = factory;
	}

	public void processOrder(Order order) {

		DiscountStrategy discount = factory.createDiscount();
		PaymentMethod payment = factory.createPayment();
		NotificationService notification = factory.createNotification();

		double total = order.getTotal();

		double discountAmount = discount.applyDiscount(total);

		double finalAmount = total - discountAmount;

		payment.pay(finalAmount);

		notification.send("Đơn hàng thành công");
	}
}