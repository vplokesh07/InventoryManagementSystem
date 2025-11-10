package com.inventory.service;

	import com.inventory.dao.ItemDAO;
	import com.inventory.model.Item;
	import java.util.List;

	public class ItemService {
	    private ItemDAO dao = new ItemDAO();

	    public Item addItem(String name, int quantity, double price, Integer supplierId) throws Exception {
	        Item item = new Item(name, quantity, price, supplierId);
	        dao.addItem(item);
	        return item;
	    }

	    public Item getItemById(int id) throws Exception {
	        return dao.getItemById(id);
	    }

	    public List<Item> listItems() throws Exception {
	        return dao.getAllItems();
	    }

	    public boolean updateItem(int id, String name, int quantity, double price, Integer supplierId) throws Exception {
	        Item item = new Item(id, name, quantity, price, supplierId);
	        return dao.updateItem(item) > 0;
	    }

	    public boolean updateQuantity(int id, int newQty) throws Exception {
	        return dao.updateQuantity(id, newQty) > 0;
	    }

	    public boolean deleteItem(int id) throws Exception {
	        return dao.deleteItem(id) > 0;
	    }

	    public List<String> getItemsWithSuppliers() throws Exception {
	        return dao.getItemsWithSupplierNames();
	    }

	    public double getTotalStockValue() throws Exception {
	        return dao.getTotalStockValue();
	    }

	    public List<Item> getItemsBelowThreshold(int threshold) throws Exception {
	        return dao.getItemsBelowThreshold(threshold);
	    }

	    public int countItems() throws Exception {
	        return dao.countItems();
	    }
	}

