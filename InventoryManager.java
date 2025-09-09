package java1;

import java.util.*;

public class InventoryManager {
	 private List<Product> products = new ArrayList<>();
	    private List<Product> salesToday = new ArrayList<>();

	    public void addProduct(Product p) {
	        products.add(p);
	    }

	    public void removeProduct(int id) {
	        products.removeIf(p -> p.getId() == id);
	    }

	    public void updateStock(int id, int qty) {
	        for (Product p : products) {
	            if (p.getId() == id) {
	                p.addStock(qty);
	            }
	        }
	    }

	    public void displayProducts() {
	        for (Product p : products) {
	            System.out.println(p);
	        }
	    }

	    public void generateBill(Map<Integer, Integer> cart) {
	        double total = 0;
	        System.out.println("\n===== BILL =====");
	        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
	            int id = entry.getKey();
	            int qty = entry.getValue();

	            for (Product p : products) {
	                if (p.getId() == id) {
	                    double itemTotal = p.finalPrice() * qty;
	                    p.reduceStock(qty);
	                    salesToday.add(p);

	                    System.out.println(p.getName() + " x " + qty + " = " + itemTotal);
	                    total += itemTotal;
	                }
	            }
	        }
	        System.out.println("TOTAL: " + total);
	        System.out.println("================\n");
	    }

	    public void lowStockReport() {
	        System.out.println("\n--- Low Stock Report ---");
	        for (Product p : products) {
	            if (p.getStockQty() < 5) {
	                System.out.println(p.getName() + " is low in stock: " + p.getStockQty());
	            }
	        }
	    }

	    public void dailySalesReport() {
	        System.out.println("\n--- Daily Sales Report ---");
	        Map<String, Integer> salesCount = new HashMap<>();
	        for (Product p : salesToday) {
	            salesCount.put(p.getName(), salesCount.getOrDefault(p.getName(), 0) + 1);
	        }
	        for (String name : salesCount.keySet()) {
	            System.out.println(name + " sold: " + salesCount.get(name));
	        }
	    }
}
