package payment;

import exception.InsufficientBalanceException;

public interface Payable {
    boolean processPayment(double amount) throws InsufficientBalanceException;
    String getMethodName();
}
