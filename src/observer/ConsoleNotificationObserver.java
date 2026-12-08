package observer;

import order.Order;

public class ConsoleNotificationObserver implements OrderObserver {
    private String channelName;

    public ConsoleNotificationObserver(String channelName) {
        this.channelName = channelName;
    }

    @Override
    public void onOrderUpdated(Order order, String message) {
        System.out.println(channelName + " Order: " + order.getOrderId() + " " + message);
    }
}
