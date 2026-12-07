package order;

public class OrderNumberGenerator {
    private static OrderNumberGenerator instance;
    private int lastNumber;

    private OrderNumberGenerator() {
        this.lastNumber = 0;
    }

    public static OrderNumberGenerator getInstance() {
        if (instance == null) {
            instance = new OrderNumberGenerator();
        }
        return instance;
    }

    public String nextOrderId() {
        lastNumber++;
        return String.format("ORD-%03d", lastNumber);
    }
}
