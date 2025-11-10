package com.inventory.model;

public class Supplier {
	
	    private int supplierId;
	    private String name;
	    private String contact;

	    public Supplier() {}

	    public Supplier(int supplierId, String name, String contact) {
	        this.supplierId = supplierId;
	        this.name = name;
	        this.contact = contact;
	    }

	    public Supplier(String name, String contact) {
	        this.name = name;
	        this.contact = contact;
	    }

	    public int getSupplierId() { return supplierId; }
	    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getContact() { return contact; }
	    public void setContact(String contact) { this.contact = contact; }

	    @Override
	    public String toString() {
	        return "Supplier{" +
	                "supplierId=" + supplierId +
	                ", name='" + name + '\'' +
	                ", contact='" + contact + '\'' +
	                '}';
	    }
	}



