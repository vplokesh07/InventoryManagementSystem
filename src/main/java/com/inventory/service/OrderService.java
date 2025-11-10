package com.inventory.service;

	import com.inventory.dao.OrderDAO;
	import com.inventory.model.Order;
	import java.util.List;

	public class OrderService {
	    private OrderDAO dao = new OrderDAO();

	    public void addOrdersBatch(List<Order> orders) throws Exception {
	        dao.addOrdersBatch(orders);
	    }
	}

