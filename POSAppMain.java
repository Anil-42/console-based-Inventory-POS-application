package java1;

import java.util.*;

public class POSAppMain {

	public static void main(String[] args) {
		InventoryManager manager = new InventoryManager();

        Electronics laptop = new Electronics(101, "Laptop", 50000, 5, 24, 18);
        Grocery rice = new Grocery(201, "Rice", 60, 50, "2025-12-01", "kg");

        manager.addProduct(laptop);
        manager.addProduct(rice);

        manager.displayProducts();

        Map<Integer, Integer> cart = new HashMap<>();
        cart.put(101, 1); 
        cart.put(201, 2);

        manager.generateBill(cart);

        manager.lowStockReport();
        manager.dailySalesReport();
	}

}
