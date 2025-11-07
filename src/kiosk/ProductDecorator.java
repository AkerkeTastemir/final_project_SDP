package kiosk;

// PATTERN 6: DECORATOR
// Allows adding new features to existing products dynamically without modifying their structure.

public abstract class ProductDecorator implements Product {
    protected Product decoratedProduct;

    public ProductDecorator(Product product) {
        this.decoratedProduct = product;
    }

    @Override
    public String getProductId() { return decoratedProduct.getProductId(); }

    @Override
    public String getName() { return decoratedProduct.getName(); }

    @Override
    public double getPrice() { return decoratedProduct.getPrice(); }
}

// Concrete Decorator 1 – Gift Wrap
class GiftWrapDecorator extends ProductDecorator {
    public GiftWrapDecorator(Product product) {
        super(product);
    }

    @Override
    public double getPrice() {
        return decoratedProduct.getPrice() + 1000.0; // add 1000 KZT for wrapping
    }

    @Override
    public String getName() {
        return decoratedProduct.getName() + " (Gift Wrapped)";
    }
}

// Concrete Decorator 2 – Warranty Extension
class WarrantyDecorator extends ProductDecorator {
    public WarrantyDecorator(Product product) {
        super(product);
    }

    @Override
    public double getPrice() {
        return decoratedProduct.getPrice() + 5000.0; // add 5000 KZT for warranty
    }

    @Override
    public String getName() {
        return decoratedProduct.getName() + " (Extended Warranty)";
    }
}
