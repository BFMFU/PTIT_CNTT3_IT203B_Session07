package bai4.repository;

import bai4.model.Order;

import java.util.List;

public interface OrderRepository {

	void save(Order order);

	List<Order> findAll();
}