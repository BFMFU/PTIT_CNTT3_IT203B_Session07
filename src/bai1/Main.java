package bai1;

public class Main {

	public static void main(String[] args) {

		Product p1 = new Product("SP01", "Laptop", 15000000);
		Product p2 = new Product("SP02", "Chuột", 300000);

		Customer customer = new Customer(
				"Nguyễn Văn A",
				"a@example.com",
				"Hà Nội"
		);

		Order order = new Order("ORD001", customer);

		order.addItem(p1, 1);
		order.addItem(p2, 2);

		OrderCalculator calculator = new OrderCalculator();
		double total = calculator.calculateTotal(order);

		System.out.println("Tổng tiền: " + (long) total);

		OrderRepository repo = new OrderRepository();
		repo.save(order);

		EmailService emailService = new EmailService();
		emailService.sendOrderConfirmation(order);
	}
}
