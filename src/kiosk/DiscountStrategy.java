package kiosk;

// PATTERN 2: STRATEGY
// (Your responsibility, Akerke, all in one file)

// 1. Strategy Interface
public interface DiscountStrategy {
    double calculateDiscount(double originalPrice);
}

// 2. Concrete Strategy 1 (inner class)
class RegularDiscount implements DiscountStrategy {
    public double calculateDiscount(double originalPrice) {
        System.out.println("Applied Regular Discount (5%)...");
        return originalPrice * 0.05;
    }
}

// 3. Concrete Strategy 2 (inner class)
class SeasonalDiscount implements DiscountStrategy {
    public double calculateDiscount(double originalPrice) {
        System.out.println("Applied Seasonal Discount (20%)...");
        return originalPrice * 0.20;
    }
}

// 4. Concrete Strategy 3 (inner class)
class VIPDiscount implements DiscountStrategy {
    public double calculateDiscount(double originalPrice) {
        System.out.println("Applied VIP Discount (35%)...");
        return originalPrice * 0.35;
    }
}