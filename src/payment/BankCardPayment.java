package payment;

import exception.InsufficientBalanceException;

public class BankCardPayment implements  Payable {
    private String maskedNumber;
    private double balance;

    public BankCardPayment(String maskedNumberNumber, double balance) {
        this.maskedNumber = maskedNumberNumber;
        this.balance = balance;
    }


    @Override
    public boolean processPayment(double amount) throws InsufficientBalanceException {
        if (amount <= 0 || balance < amount) {
            throw new InsufficientBalanceException(amount, balance);
        }
        balance -= amount;
        return true;
    }

    @Override
    public String getMethodName() {
        return "Bank Card (" + maskedNumber + " )";
    }
}
