package com.inventory.model;

	import java.sql.Date;

	public class Order {
	    private int orderId;
	    private int itemId;
	    private int quantity;
	    private Date orderDate;

	    public Order() {}

	    public Order(int orderId, int itemId, int quantity, Date orderDate) {
	        this.orderId = orderId;
	        this.itemId = itemId;
	        this.quantity = quantity;
	        this.orderDate = orderDate;
	    }

	    public Order(int itemId, int quantity, Date orderDate) {
	        this.itemId = itemId;
	        this.quantity = quantity;
	        this.orderDate = orderDate;
	    }

	    public int getOrderId() { return orderId; }
	    public void setOrderId(int orderId) { this.orderId = orderId; }

	    public int getItemId() { return itemId; }
	    public void setItemId(int itemId) { this.itemId = itemId; }

	    public int getQuantity() { return quantity; }
	    public void setQuantity(int quantity) { this.quantity = quantity; }

	    public Date getOrderDate() { return orderDate; }
	    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }

	    @Override
	    public String toString() {
	        return "Order{" +
	                "orderId=" + orderId +
	                ", itemId=" + itemId +
	                ", quantity=" + quantity +
	                ", orderDate=" + orderDate +
	                '}';
	    }
	}

