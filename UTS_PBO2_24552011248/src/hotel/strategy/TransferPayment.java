package hotel.strategy;

public class TransferPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran via Transfer: Rp " + amount);
    }
}