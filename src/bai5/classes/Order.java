package bai5.classes;

import java.util.ArrayList;
import java.util.List;

import java.util.*;

public class Order {
	private String id;
	private Customer customer;
	private List<OrderItem> items = new ArrayList<>();

	public Order(String id, Customer customer) {
		this.id = id;
		this.customer = customer;
	}

	public void addItem(OrderItem item) {
		items.add(item);
	}

	public double getTotal() {
		return items.stream().mapToDouble(OrderItem::getTotal).sum();
	}

	public List<OrderItem> getItems() {
		return items;
	}

	public Customer getCustomer() {
		return customer;
	}

	public String getId() {
		return id;
	}
}