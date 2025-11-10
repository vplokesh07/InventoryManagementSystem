package com.inventory.dao;

	import com.inventory.model.Item;
	import java.sql.*;
	import java.util.ArrayList;
	import java.util.List;

	public class ItemDAO {

	    public int addItem(Item item) throws Exception {
	        String sql = "INSERT INTO items (name, quantity, price, supplier_id) VALUES (?, ?, ?, ?)";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	            ps.setString(1, item.getName());
	            ps.setInt(2, item.getQuantity());
	            ps.setDouble(3, item.getPrice());
	            if (item.getSupplierId() == null) ps.setNull(4, Types.INTEGER);
	            else ps.setInt(4, item.getSupplierId());
	            int affected = ps.executeUpdate();
	            if (affected == 0) return 0;
	            try (ResultSet rs = ps.getGeneratedKeys()) {
	                if (rs.next()) item.setItemId(rs.getInt(1));
	            }
	            return affected;
	        }
	    }

	    public Item getItemById(int itemId) throws Exception {
	        String sql = "SELECT item_id, name, quantity, price, supplier_id FROM items WHERE item_id = ?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, itemId);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    Integer supId = rs.getObject("supplier_id") == null ? null : rs.getInt("supplier_id");
	                    return new Item(rs.getInt("item_id"), rs.getString("name"), rs.getInt("quantity"), rs.getDouble("price"), supId);
	                }
	                return null;
	            }
	        }
	    }

	    public List<Item> getAllItems() throws Exception {
	        String sql = "SELECT item_id, name, quantity, price, supplier_id FROM items";
	        List<Item> list = new ArrayList<Item>();
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Integer supId = rs.getObject("supplier_id") == null ? null : rs.getInt("supplier_id");
	                list.add(new Item(rs.getInt("item_id"), rs.getString("name"), rs.getInt("quantity"), rs.getDouble("price"), supId));
	            }
	        }
	        return list;
	    }

	    public int updateItem(Item item) throws Exception {
	        String sql = "UPDATE items SET name = ?, quantity = ?, price = ?, supplier_id = ? WHERE item_id = ?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, item.getName());
	            ps.setInt(2, item.getQuantity());
	            ps.setDouble(3, item.getPrice());
	            if (item.getSupplierId() == null) ps.setNull(4, Types.INTEGER);
	            else ps.setInt(4, item.getSupplierId());
	            ps.setInt(5, item.getItemId());
	            return ps.executeUpdate();
	        }
	    }

	    public int updateQuantity(int itemId, int newQuantity) throws Exception {
	        String sql = "UPDATE items SET quantity = ? WHERE item_id = ?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, newQuantity);
	            ps.setInt(2, itemId);
	            return ps.executeUpdate();
	        }
	    }

	    public int deleteItem(int itemId) throws Exception {
	        String sql = "DELETE FROM items WHERE item_id = ?";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, itemId);
	            return ps.executeUpdate();
	        }
	    }

	    public List<String> getItemsWithSupplierNames() throws Exception {
	        String sql = "SELECT i.item_id, i.name AS item_name, s.supplier_id, s.name AS supplier_name " +
	                     "FROM items i LEFT JOIN suppliers s ON i.supplier_id = s.supplier_id";
	        List<String> result = new ArrayList<String>();
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                int iid = rs.getInt("item_id");
	                String iname = rs.getString("item_name");
	                String sname = rs.getString("supplier_name");
	                if (sname == null) sname = "No Supplier";
	                result.add("[" + iid + "] " + iname + " - Supplier: " + sname);
	            }
	        }
	        return result;
	    }

	    public double getTotalStockValue() throws Exception {
	        String sql = "SELECT SUM(quantity * price) AS total_value FROM items";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) return rs.getDouble("total_value");
	            return 0.0;
	        }
	    }

	    public List<Item> getItemsBelowThreshold(int threshold) throws Exception {
	        String sql = "SELECT item_id, name, quantity, price, supplier_id FROM items WHERE quantity <= ?";
	        List<Item> list = new ArrayList<Item>();
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, threshold);
	            try (ResultSet rs = ps.executeQuery()) {
	                while (rs.next()) {
	                    Integer supId = rs.getObject("supplier_id") == null ? null : rs.getInt("supplier_id");
	                    list.add(new Item(rs.getInt("item_id"), rs.getString("name"), rs.getInt("quantity"), rs.getDouble("price"), supId));
	                }
	            }
	        }
	        return list;
	    }

	    public int countItems() throws Exception {
	        String sql = "SELECT COUNT(*) AS cnt FROM items";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) return rs.getInt("cnt");
	            return 0;
	        }
	    }
	}

