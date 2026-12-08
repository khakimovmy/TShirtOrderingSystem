package observer;

import order.Order;

public interface OrderObserver {
    void onOrderUpdated(Order order, String message);
}
