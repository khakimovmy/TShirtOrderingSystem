package payment;

public interface Payable {
    boolean processPayment(double amount);
    String getMethodName();
    double getBalance();
}
