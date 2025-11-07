package kiosk;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Initializing Kiosk System ---");

        // 1. (Observer Pattern) Setup.
        // SalesData and DashboardDisplay are from SalesObserver.java
        SalesData salesData = new SalesData();
        DashboardDisplay dashboard = new DashboardDisplay();
        salesData.addObserver(dashboard);

        // 2. (Facade Pattern) Create your Facade.
        StoreKioskFacade kiosk = new StoreKioskFacade(salesData);

        // 3. (Adapter Pattern) Prepare payment methods
        // QRPaymentAdapter and CardPaymentAdapter are from PaymentAdapter.java
        PaymentAdapter qrPay = new QRPaymentAdapter();
        PaymentAdapter cardPay = new CardPaymentAdapter();

        // --- PURCHASE SIMULATION ---

        // Purchase 1: VIP, Card, with Warranty and Gift Wrap
        System.out.println("\n=== Customer 1 (VIP) ===");
        kiosk.purchaseProduct("EL-001", "VIP", cardPay, true, true);

        // Purchase 2: Regular customer, QR payment
        System.out.println("\n=== Customer 2 (Regular) ===");
        kiosk.purchaseProduct("CL-002", "REGULAR", qrPay, false, false);

        // Purchase 3: Seasonal Sale, QR payment, with Gift Wrap
        System.out.println("\n=== Customer 3 (Seasonal) ===");
        kiosk.purchaseProduct("FD-003", "SEASONAL", qrPay, true, false);

        // Purchase 4: Error - Out of stock
        System.out.println("\n=== Customer 4 (Out of Stock) ===");
        kiosk.purchaseProduct("XYZ-999", "REGULAR", cardPay, false, false);
    }
}