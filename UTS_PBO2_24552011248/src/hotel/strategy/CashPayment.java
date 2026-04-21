package hotel.strategy;

public class CashPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran Tunai: Rp " + amount);
    }
}