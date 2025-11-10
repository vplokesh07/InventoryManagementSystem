package com.inventory.dao;

	import com.inventory.model.Supplier;
	import java.sql.*;
	import java.util.ArrayList;
	import java.util.List;

	public class SupplierDAO {

	    public int addSupplier(Supplier supplier) throws Exception {
	        String sql = "INSERT INTO suppliers (name, contact) VALUES (?, ?)";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	            ps.setString(1, supplier.getName());
	            ps.setString(2, supplier.getContact());
	            int affected = ps.executeUpdate();
	            if (affected == 0) return 0;
	            try (ResultSet rs = ps.getGeneratedKeys()) {
	                if (rs.next()) {
	                    supplier.setSupplierId(rs.getInt(1));
	                }
	            }
	            return affected;
	        }
	    }

	    public Supplier getSupplierById(int supplierId) throws Exception {
	        String sql = "SELECT supplier_id, name, contact FROM suppliers WHERE supplier_id = ?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, supplierId);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    return new Supplier(rs.getInt("supplier_id"), rs.getString("name"), rs.getString("contact"));
	                } else {
	                    return null;
	                }
	            }
	        }
	    }

	    public List<Supplier> getAllSuppliers() throws Exception {
	        String sql = "SELECT supplier_id, name, contact FROM suppliers";
	        List<Supplier> list = new ArrayList<Supplier>();
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                list.add(new Supplier(rs.getInt("supplier_id"), rs.getString("name"), rs.getString("contact")));
	            }
	        }
	        return list;
	    }

	    public int updateSupplier(Supplier supplier) throws Exception {
	        String sql = "UPDATE suppliers SET name = ?, contact = ? WHERE supplier_id = ?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, supplier.getName());
	            ps.setString(2, supplier.getContact());
	            ps.setInt(3, supplier.getSupplierId());
	            return ps.executeUpdate();
	        }
	    }

	    public int deleteSupplier(int supplierId) throws Exception {
	        String sql = "DELETE FROM suppliers WHERE supplier_id = ?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, supplierId);
	            return ps.executeUpdate();
	        }
	    }
	}

