package kiosk;

// PATTERN 5: FACTORY METHOD
// Responsible for creating Product objects of different types.

interface Product {
    String getProductId();
    String getName();
    double getPrice();
}

// Concrete Product 1
class Electronics implements Product {
    @Override
    public String getProductId() { return "EL-001"; }
    @Override
    public String getName() { return "Laptop"; }
    @Override
    public double getPrice() { return 350000.0; }
}

// Concrete Product 2
class Clothing implements Product {
    @Override
    public String getProductId() { return "CL-002"; }
    @Override
    public String getName() { return "Jacket"; }
    @Override
    public double getPrice() { return 45000.0; }
}

// Concrete Product 3
class Food implements Product {
    @Override
    public String getProductId() { return "FD-003"; }
    @Override
    public String getName() { return "Sandwich"; }
    @Override
    public double getPrice() { return 1500.0; }
}

// Factory class that creates products based on product ID
public class ProductFactory {
    public Product createProduct(String productId) {
        System.out.println("ProductFactory: Creating product " + productId);
        if ("EL-001".equals(productId)) {
            return new Electronics();
        } else if ("CL-002".equals(productId)) {
            return new Clothing();
        } else if ("FD-003".equals(productId)) {
            return new Food();
        }

        // Return a dummy product to avoid NullPointerException
        return new Product() {
            public String getProductId() { return "ERR"; }
            public String getName() { return "Unknown Product"; }
            public double getPrice() { return 0.0; }
        };
    }
}
