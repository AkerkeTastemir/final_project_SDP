package kiosk;

// Pattern 4: ADAPTER

// Target interface (used by the Facade)
public interface PaymentAdapter {
    boolean pay(double amount);
}

// Legacy systems that we are adapting
class QRPaymentSystem {
    public void processQRPayment(double total) {
        System.out.println("Processing " + total + " via QR Code... Success.");
    }
}

class CardPaymentSystem {
    public boolean chargeCreditCard(double amount) {
        System.out.println("Charging " + amount + " from Credit Card... Success.");
        return true;
    }
}

// Concrete Adapter for QR payments
class QRPaymentAdapter implements PaymentAdapter {
    private final QRPaymentSystem qrApi = new QRPaymentSystem();

    @Override
    public boolean pay(double amount) {
        qrApi.processQRPayment(amount);
        return true;
    }
}

// Concrete Adapter for Card payments
class CardPaymentAdapter implements PaymentAdapter {
    private final CardPaymentSystem cardApi = new CardPaymentSystem();

    @Override
    public boolean pay(double amount) {
        return cardApi.chargeCreditCard(amount);
    }
}
