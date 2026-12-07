package observer;

import order.Order;

public class ConsoleNotificationObserver {
    private String channelName;

    public ConsoleNotificationObserver(String channelName) {
        this.channelName = channelName;
    }

    public void onOrderUpdated(Order order, String message) {
        System.out.println("Order: " + order.getOrderId() + " " + message);
    }
}
