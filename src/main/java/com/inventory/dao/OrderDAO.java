package com.inventory.dao;

	import com.inventory.model.Order;
	import java.sql.*;
	import java.util.List;

	public class OrderDAO {

	    /**
	     * Batch insert orders. This method uses a transaction: inserts orders and updates item quantities.
	     * If any step fails, it rolls back.
	     */
	    public void addOrdersBatch(List<Order> orders) throws Exception {
	        String insertOrderSql = "INSERT INTO orders (item_id, quantity, order_date) VALUES (?, ?, ?)";
	        String updateItemSql = "UPDATE items SET quantity = quantity + ? WHERE item_id = ?";
	        Connection con = null;
	        PreparedStatement psOrder = null;
	        PreparedStatement psUpdateItem = null;

	        try {
	            con = DBConnection.getConnection();
	            con.setAutoCommit(false); // start transaction

	            psOrder = con.prepareStatement(insertOrderSql, Statement.RETURN_GENERATED_KEYS);
	            psUpdateItem = con.prepareStatement(updateItemSql);

	            for (Order o : orders) {
	                psOrder.setInt(1, o.getItemId());
	                psOrder.setInt(2, o.getQuantity());
	                psOrder.setDate(3, o.getOrderDate());
	                psOrder.addBatch();

	                psUpdateItem.setInt(1, o.getQuantity());
	                psUpdateItem.setInt(2, o.getItemId());
	                psUpdateItem.addBatch();
	            }

	            psOrder.executeBatch();
	            psUpdateItem.executeBatch();

	            con.commit();
	        } catch (Exception e) {
	            if (con != null) {
	                try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
	            }
	            throw e;
	        } finally {
	            if (psOrder != null) try { psOrder.close(); } catch (Exception ex) {}
	            if (psUpdateItem != null) try { psUpdateItem.close(); } catch (Exception ex) {}
	            if (con != null) try { con.setAutoCommit(true); } catch (Exception ex) {}
	        }
	    }
	}

