package exception;

public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(double needed, double available) {
        super(String.format("Insufficient balance: needed $%.2f, available $%.2f.", needed, available));
    }
}
