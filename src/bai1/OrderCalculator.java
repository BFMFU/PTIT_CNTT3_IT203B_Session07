package bai1;

public class OrderCalculator {

	public double calculateTotal(Order order) {
		System.out.println("Tính tổng tiền");

		double total = 0;

		for (OrderItem item : order.getItems()) {
			total += item.getTotalPrice();
		}

		order.setTotal(total);
		return total;
	}
}