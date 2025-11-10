package com.inventory.model;

public class Item {

	    private int itemId;
	    private String name;
	    private int quantity;
	    private double price;
	    private Integer supplierId; // can be null

	    public Item() {}

	    public Item(int itemId, String name, int quantity, double price, Integer supplierId) {
	        this.itemId = itemId;
	        this.name = name;
	        this.quantity = quantity;
	        this.price = price;
	        this.supplierId = supplierId;
	    }

	    public Item(String name, int quantity, double price, Integer supplierId) {
	        this.name = name;
	        this.quantity = quantity;
	        this.price = price;
	        this.supplierId = supplierId;
	    }

	    public int getItemId() { return itemId; }
	    public void setItemId(int itemId) { this.itemId = itemId; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public int getQuantity() { return quantity; }
	    public void setQuantity(int quantity) { this.quantity = quantity; }

	    public double getPrice() { return price; }
	    public void setPrice(double price) { this.price = price; }

	    public Integer getSupplierId() { return supplierId; }
	    public void setSupplierId(Integer supplierId) { this.supplierId = supplierId; }

	    @Override
	    public String toString() {
	        return "Item{" +
	                "itemId=" + itemId +
	                ", name='" + name + '\'' +
	                ", quantity=" + quantity +
	                ", price=" + price +
	                ", supplierId=" + supplierId +
	                '}';
	    }
	}


