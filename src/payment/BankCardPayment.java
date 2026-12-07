package payment;

public class BankCardPayment implements  Payable {
    private String maskedNumber;
    private double balance;

    public BankCardPayment(String maskedNumberNumber, double balance) {
        this.maskedNumber = maskedNumberNumber;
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
        return "Bank Card (" + maskedNumber + " )";
    }
}
