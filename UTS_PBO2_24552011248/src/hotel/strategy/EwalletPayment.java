package hotel.strategy;

public class EWalletPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran via E-Wallet: Rp " + amount);
    }
}