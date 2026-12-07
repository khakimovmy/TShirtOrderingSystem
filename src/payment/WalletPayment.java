package payment;

public class WalletPayment implements  Payable {
    private String walletId;
    private double balance;

    public WalletPayment(String walletId, double balance) {
        this.walletId = walletId;
        this.balance = balance;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount <= 0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    public String getMethodName() {
        return "Digital Wallet (" + walletId + ")";
    }
}
