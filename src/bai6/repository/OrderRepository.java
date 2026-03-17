package bai6.repository;

import bai5.classes.Order;

import java.util.List;

public interface OrderRepository {
	void save(Order order);
	List<Order> findAll();
}