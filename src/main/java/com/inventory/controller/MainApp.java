package com.inventory.controller;

	import com.inventory.model.Item;
	import com.inventory.model.Supplier;
	import com.inventory.model.Order;
	import com.inventory.service.ItemService;
	import com.inventory.service.SupplierService;
	import com.inventory.service.OrderService;

	import java.sql.Date;
	import java.util.ArrayList;
	import java.util.List;
	import java.util.Scanner;

	public class MainApp {

	    private static final Scanner sc = new Scanner(System.in);
	    private static final ItemService itemService = new ItemService();
	    private static final SupplierService supplierService = new SupplierService();
	    private static final OrderService orderService = new OrderService();

	    public static void main(String[] args) {
	        printWelcome();
	        while (true) {
	            try {
	                showMenu();
	                int choice = readInt("Enter choice: ");
	                switch (choice) {
	                    case 1:
	                        addSupplierFlow();
	                        break;
	                    case 2:
	                        listSuppliersFlow();
	                        break;
	                    case 3:
	                        addItemFlow();
	                        break;
	                    case 4:
	                        listItemsFlow();
	                        break;
	                    case 5:
	                        updateItemFlow();
	                        break;
	                    case 6:
	                        updateQuantityFlow();
	                        break;
	                    case 7:
	                        deleteItemFlow();
	                        break;
	                    case 8:
	                        showItemsWithSuppliersFlow();
	                        break;
	                    case 9:
	                        showTotalStockValueFlow();
	                        break;
	                    case 10:
	                        batchInsertOrdersFlow();
	                        break;
	                    case 11:
	                        lowStockAlertFlow();
	                        break;
	                    case 12:
	                        System.out.println("Exiting. Bye!");
	                        sc.close();
	                        System.exit(0);
	                    default:
	                        System.out.println("Invalid choice. Try again.");
	                }
	            } catch (Exception e) {
	                System.out.println("ERROR: " + e.getMessage());
	                e.printStackTrace(System.out);
	            }
	        }
	    }

	    private static void printWelcome() {
	        System.out.println("======================================");
	        System.out.println(" Inventory Management System (JDBC) ");
	        System.out.println("======================================");
	    }

	    private static void showMenu() {
	        System.out.println("\nMenu:");
	        System.out.println("1. Add Supplier");
	        System.out.println("2. List Suppliers");
	        System.out.println("3. Add Item");
	        System.out.println("4. List Items");
	        System.out.println("5. Update Item (full)");
	        System.out.println("6. Update Item Quantity");
	        System.out.println("7. Delete Item");
	        System.out.println("8. Show Items with Supplier Names (JOIN)");
	        System.out.println("9. Show Total Stock Value (SUM)");
	        System.out.println("10. Batch Insert Orders (transaction)");
	        System.out.println("11. Show items below threshold (low stock alert)");
	        System.out.println("12. Exit");
	    }

	    // --- flows ---
	    private static void addSupplierFlow() throws Exception {
	        System.out.println("\n--- Add Supplier ---");
	        String name = readLine("Supplier name: ");
	        String contact = readLine("Contact: ");
	        Supplier s = supplierService.addSupplier(name, contact);
	        System.out.println("Supplier added: " + s);
	    }

	    private static void listSuppliersFlow() throws Exception {
	        System.out.println("\n--- Suppliers List ---");
	        List<Supplier> list = supplierService.listSuppliers();
	        for (Supplier s : list) System.out.println(s);
	    }

	    private static void addItemFlow() throws Exception {
	        System.out.println("\n--- Add Item ---");
	        String name = readLine("Item name: ");
	        int qty = readInt("Quantity: ");
	        double price = readDouble("Price: ");
	        String supInput = readLine("Supplier ID (or leave empty for none): ");
	        Integer sid = null;
	        if (!supInput.trim().isEmpty()) sid = Integer.parseInt(supInput.trim());
	        Item item = itemService.addItem(name, qty, price, sid);
	        System.out.println("Item added: " + item);
	    }

	    private static void listItemsFlow() throws Exception {
	        System.out.println("\n--- Items List ---");
	        List<Item> list = itemService.listItems();
	        for (Item it : list) System.out.println(it);
	        System.out.println("Total items: " + itemService.countItems());
	    }

	    private static void updateItemFlow() throws Exception {
	        System.out.println("\n--- Update Item ---");
	        int id = readInt("Item ID to update: ");
	        Item it = itemService.getItemById(id);
	        if (it == null) {
	            System.out.println("Item not found.");
	            return;
	        }
	        System.out.println("Current: " + it);
	        String name = readLine("New name (leave empty to keep): ");
	        if (name.trim().isEmpty()) name = it.getName();
	        String qtyStr = readLine("New quantity (leave empty to keep): ");
	        int qty = qtyStr.trim().isEmpty() ? it.getQuantity() : Integer.parseInt(qtyStr);
	        String priceStr = readLine("New price (leave empty to keep): ");
	        double price = priceStr.trim().isEmpty() ? it.getPrice() : Double.parseDouble(priceStr);
	        String supStr = readLine("New supplier id (leave empty to keep): ");
	        Integer sid = supStr.trim().isEmpty() ? it.getSupplierId() : Integer.parseInt(supStr);
	        boolean ok = itemService.updateItem(id, name, qty, price, sid);
	        System.out.println(ok ? "Item updated." : "No update done.");
	    }

	    private static void updateQuantityFlow() throws Exception {
	        System.out.println("\n--- Update Quantity ---");
	        int id = readInt("Item ID: ");
	        int qty = readInt("New quantity: ");
	        boolean ok = itemService.updateQuantity(id, qty);
	        System.out.println(ok ? "Quantity updated." : "No update done.");
	    }

	    private static void deleteItemFlow() throws Exception {
	        System.out.println("\n--- Delete Item ---");
	        int id = readInt("Item ID: ");
	        boolean ok = itemService.deleteItem(id);
	        System.out.println(ok ? "Item deleted." : "Delete failed.");
	    }

	    private static void showItemsWithSuppliersFlow() throws Exception {
	        System.out.println("\n--- Items with Suppliers ---");
	        List<String> rows = itemService.getItemsWithSuppliers();
	        for (String r : rows) System.out.println(r);
	    }

	    private static void showTotalStockValueFlow() throws Exception {
	        System.out.println("\n--- Total Stock Value ---");
	        double total = itemService.getTotalStockValue();
	        System.out.printf("Total stock value: ₹%.2f%n", total);
	    }

	    private static void batchInsertOrdersFlow() throws Exception {
	        System.out.println("\n--- Batch Insert Orders ---");
	        int n = readInt("How many orders to insert: ");
	        List<Order> orders = new ArrayList<Order>();
	        for (int i = 0; i < n; i++) {
	            System.out.println("Order #" + (i + 1));
	            int itemId = readInt("  Item ID: ");
	            int qty = readInt("  Quantity: ");
	            Date d = new Date(System.currentTimeMillis());
	            orders.add(new Order(itemId, qty, d));
	        }
	        orderService.addOrdersBatch(orders);
	        System.out.println("Batch orders processed successfully (orders inserted and item quantities updated).");
	    }

	    private static void lowStockAlertFlow() throws Exception {
	        System.out.println("\n--- Low Stock Alert ---");
	        int threshold = readInt("Enter threshold (e.g., 5): ");
	        List<Item> low = itemService.getItemsBelowThreshold(threshold);
	        if (low.isEmpty()) {
	            System.out.println("No items below or equal to threshold.");
	        } else {
	            System.out.println("Items low in stock:");
	            for (Item it : low) {
	                System.out.println(" - " + it.getItemId() + " | " + it.getName() + " | Qty: " + it.getQuantity());
	            }
	        }
	    }

	    // --- helpers ---
	    private static String readLine(String prompt) {
	        System.out.print(prompt);
	        return sc.nextLine();
	    }

	    private static int readInt(String prompt) {
	        while (true) {
	            try {
	                System.out.print(prompt);
	                String line = sc.nextLine();
	                return Integer.parseInt(line.trim());
	            } catch (Exception e) {
	                System.out.println("Enter a valid integer.");
	            }
	        }
	    }

	    private static double readDouble(String prompt) {
	        while (true) {
	            try {
	                System.out.print(prompt);
	                String line = sc.nextLine();
	                return Double.parseDouble(line.trim());
	            } catch (Exception e) {
	                System.out.println("Enter a valid decimal number.");
	            }
	        }
	    }
	}

