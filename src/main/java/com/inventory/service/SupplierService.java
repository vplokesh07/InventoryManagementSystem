package com.inventory.service;

	import com.inventory.dao.SupplierDAO;
	import com.inventory.model.Supplier;
	import java.util.List;

	public class SupplierService {
	    private SupplierDAO dao = new SupplierDAO();

	    public Supplier addSupplier(String name, String contact) throws Exception {
	        Supplier s = new Supplier(name, contact);
	        dao.addSupplier(s);
	        return s;
	    }

	    public Supplier getSupplierById(int id) throws Exception {
	        return dao.getSupplierById(id);
	    }

	    public List<Supplier> listSuppliers() throws Exception {
	        return dao.getAllSuppliers();
	    }

	    public boolean updateSupplier(int id, String name, String contact) throws Exception {
	        Supplier s = new Supplier(id, name, contact);
	        return dao.updateSupplier(s) > 0;
	    }

	    public boolean deleteSupplier(int id) throws Exception {
	        return dao.deleteSupplier(id) > 0;
	    }
	}

