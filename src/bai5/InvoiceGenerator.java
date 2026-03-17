package bai5;

import bai5.classes.Order;
import bai5.classes.OrderItem;

public class InvoiceGenerator {

	public static void generate(Order order, double discount) {

		System.out.println("=== HÓA ĐƠN ===");

		System.out.println("Khách: " + order.getCustomer().getName());

		for (OrderItem item : order.getItems()) {

			System.out.println(
					item.getProduct().getId() +
							" - Số lượng: " + item.getQuantity() +
							" - Đơn giá: " + item.getProduct().getPrice() +
							" - Thành tiền: " + item.getTotal()
			);
		}

		double total = order.getTotal();

		System.out.println("Tổng tiền: " + total);
		System.out.println("Giảm giá: " + discount);
		System.out.println("Cần thanh toán: " + (total - discount));
	}
}