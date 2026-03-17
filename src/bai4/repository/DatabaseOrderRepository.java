package bai4.repository;

import bai4.model.Order;

import java.util.ArrayList;
import java.util.List;

public class DatabaseOrderRepository implements OrderRepository {

	private List<Order> orders = new ArrayList<>();

	@Override
	public void save(Order order) {
		orders.add(order);
		System.out.println("Lưu đơn hàng vào database: " + order.getOrderId());
	}

	@Override
	public List<Order> findAll() {
		return orders;
	}
}