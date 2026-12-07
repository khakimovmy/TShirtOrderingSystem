package observer;

import order.Order;

public interface OrderObserver {
    void onOrderUpdate(Order order, String message);
}
