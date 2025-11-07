package kiosk;

import java.util.ArrayList;
import java.util.List;

// Pattern 3: OBSERVER

// Observer interface
public interface SalesObserver {
    void update(Product product, double finalPrice);
}

// Subject
class SalesData {
    private final List<SalesObserver> observers = new ArrayList<>();

    // Add new observer to the list
    public void addObserver(SalesObserver observer) {
        observers.add(observer);
    }

    // Remove existing observer
    public void removeObserver(SalesObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers when a sale happens
    public void notifyObservers(Product product, double finalPrice) {
        System.out.println("SalesData: notifying observers about new sale...");
        for (SalesObserver observer : observers) {
            observer.update(product, finalPrice);
        }
    }
}

// 3. Concrete Observer
class DashboardDisplay implements SalesObserver {

    @Override
    public void update(Product product, double finalPrice) {
        System.out.println("\n--- [OBSERVER: Dashboard Update] ---");
        System.out.println("New sale recorded: " + product.getName());
        System.out.println("Amount: " + finalPrice);
        System.out.println("-------------------------------------------\n");
    }
}
