package bai4;

import bai4.model.Order;
import bai4.notification.SMSNotification;
import bai4.repository.DatabaseOrderRepository;
import bai4.repository.FileOrderRepository;
import bai4.repository.OrderRepository;
import bai4.service.EmailService;
import bai4.service.NotificationService;
import bai4.service.OrderService;

public class Main {

	public static void main(String[] args) {

		OrderRepository repo1 = new FileOrderRepository();
		NotificationService notify1 = new EmailService();

		OrderService service1 = new OrderService(repo1, notify1);

		Order order1 = new Order("ORD001");
		service1.createOrder(order1);

		System.out.println();

		OrderRepository repo2 = new DatabaseOrderRepository();
		NotificationService notify2 = new SMSNotification();

		OrderService service2 = new OrderService(repo2, notify2);

		Order order2 = new Order("ORD002");
		service2.createOrder(order2);
	}
}