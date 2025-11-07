package kiosk;

import java.util.HashMap;
import java.util.Map;

// Общий служебный класс (реализован как Singleton)

public class InventoryManager {

    private static final InventoryManager INSTANCE = new InventoryManager();
    private Map<String, Integer> stock = new HashMap<>();

    // Приватный конструктор, чтобы он был один
    private InventoryManager() {
        // Имитация склада
        stock.put("EL-001", 10); // Ноутбук
        stock.put("CL-002", 20); // Куртка
        stock.put("FD-003", 50); // Сэндвич
    }

    public static InventoryManager getInstance() {
        return INSTANCE;
    }

    public boolean checkStock(String productId) {
        return stock.getOrDefault(productId, 0) > 0;
    }

    public void reduceStock(String productId) {
        if (checkStock(productId)) {
            stock.put(productId, stock.get(productId) - 1);
            System.out.println("Склад: Остаток " + productId + " уменьшен.");
        }
    }
}