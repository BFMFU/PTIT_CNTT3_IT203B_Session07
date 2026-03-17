package bai5.service;

import bai5.InvoiceGenerator;
import bai5.classes.Order;
import bai5.discount.DiscountStrategy;
import bai5.notification.NotificationService;
import bai5.payment.PaymentMethod;
import bai5.repository.OrderRepository;

public class OrderService {

	private OrderRepository repository;
	private NotificationService notification;

	public OrderService(OrderRepository repository,
	                    NotificationService notification) {

		this.repository = repository;
		this.notification = notification;
	}

	public void processOrder(Order order,
	                         DiscountStrategy discountStrategy,
	                         PaymentMethod payment) {

		double total = order.getTotal();

		double discount = discountStrategy.applyDiscount(total);

		double finalAmount = total - discount;

		InvoiceGenerator.generate(order, discount);

		payment.pay(finalAmount);

		repository.save(order);

		notification.send("Order success");
	}
}