package kiosk;

// PATTERN 1: FACADE

public class StoreKioskFacade {

    // Subsystems (other patterns)
    private final ProductFactory productFactory;
    private final InventoryManager inventoryManager;
    private final SalesData salesData; // From SalesObserver.java

    public StoreKioskFacade(SalesData salesData) {
        this.productFactory = new ProductFactory();              // (Pattern 5: Factory)
        this.inventoryManager = InventoryManager.getInstance();  // (Common Singleton)
        this.salesData = salesData;                              // (Pattern 3: Observer Subject)
    }

    /**
     * Main purchase method coordinating all patterns.
     */
    public void purchaseProduct(String productId,
                                String customerType,
                                PaymentAdapter paymentMethod,  // (Pattern 4: Adapter)
                                boolean giftWrap,
                                boolean extendedWarranty) {

        System.out.println("\n--- [FACADE] New Purchase Initiated ---");

        // 1. Check stock availability
        if (!inventoryManager.checkStock(productId)) {
            System.out.println("Error: Product " + productId + " is out of stock.");
            return;
        }

        // 2. (Pattern 5: Factory) Create product
        Product product = productFactory.createProduct(productId);
        if (product.getProductId().equals("ERR")) {
            System.out.println("Error: Product with ID " + productId + " not found.");
            return;
        }

        // 3. (Pattern 6: Decorator) Apply decorators
        if (giftWrap) {
            product = new GiftWrapDecorator(product); // from ProductDecorator.java
        }
        if (extendedWarranty) {
            product = new WarrantyDecorator(product); // from ProductDecorator.java
        }

        System.out.println("Selected product: " + product.getName());

        // 4. (Pattern 2: Strategy) Choose discount strategy
        kiosk.DiscountStrategy strategy; // from DiscountStrategy.java
        if ("VIP".equals(customerType)) {
            strategy = new VIPDiscount();
        } else if ("SEASONAL".equals(customerType)) {
            strategy = new SeasonalDiscount();
        } else {
            strategy = new RegularDiscount();
        }

        double originalPrice = product.getPrice();
        double discount = strategy.calculateDiscount(originalPrice);
        double finalPrice = originalPrice - discount;

        System.out.println("Regular price: " + originalPrice);
        System.out.println("Discount: " + discount);
        System.out.println("Final price: " + finalPrice);

        // 5. (Pattern 4: Adapter) Process payment
        if (paymentMethod.pay(finalPrice)) {
            System.out.println("Payment successful!");

            // 6. Update inventory
            inventoryManager.reduceStock(productId);

            inventoryManager.printStock();

            // 7. (Pattern 3: Observer) Notify sales dashboard
            salesData.notifyObservers(product, finalPrice);

            System.out.println("--- [FACADE] Purchase completed ---");
        } else {
            System.out.println("--- [FACADE] Payment error ---");
        }
    }
}