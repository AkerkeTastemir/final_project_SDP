package kiosk;

import java.util.HashMap;
import java.util.Map;

// 🔧 Common utility class used by the Facade
// Implements the Singleton pattern — only one instance of InventoryManager exists
// This class manages the product stock and simulates a simple warehouse system
public class InventoryManager {

    // Single instance (Singleton)
    private static final InventoryManager INSTANCE = new InventoryManager();

    // Product stock storage (ProductID → Quantity)
    private Map<String, Integer> stock = new HashMap<>();

    // Private constructor to prevent creating multiple instances
    private InventoryManager() {
        // Simulated warehouse stock
        stock.put("EL-001", 10); // Laptop
        stock.put("CL-002", 20); // Jacket
        stock.put("FD-003", 50); // Sandwich
        System.out.println("InventoryManager initialized with default stock.");
    }

    // Access point to the single instance (Singleton getter)
    public static InventoryManager getInstance() {
        return INSTANCE;
    }

    // Check if the product is available in stock
    public boolean checkStock(String productId) {
        return stock.getOrDefault(productId, 0) > 0;
    }

    // Reduce product quantity after a successful purchase
    public void reduceStock(String productId) {
        if (checkStock(productId)) {
            stock.put(productId, stock.get(productId) - 1);
            System.out.println("Inventory: " + productId + " stock reduced by 1.");
        } else {
            System.out.println("Inventory Warning: " + productId + " is out of stock!");
        }
    }

    // 🆕 Visualization method — displays the current stock in the console
    public void printStock() {
        System.out.println("\n=== 🏬 Current Inventory Status ===");
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            System.out.println("Product ID: " + entry.getKey() + " | Remaining: " + entry.getValue());
        }
        System.out.println("====================================\n");
    }
}