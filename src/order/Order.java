package order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import enums.OrderStatus;
import exception.InsufficientBalanceException;
import observer.OrderObservable;
import observer.OrderObserver;
import payment.Payable;
import product.CustomizableItem;

public class Order implements OrderObservable {
    private String orderId;
    private List<CustomizableItem> items;
    private OrderStatus status;
    private List<OrderObserver> observers;

    public Order(String orderId) {
        this.orderId = Objects.requireNonNull(orderId);
        this.items = new ArrayList<>();
        this.status = OrderStatus.NEW;
        this.observers = new ArrayList<>();
    }

    public void addItem(CustomizableItem item) {
        Objects.requireNonNull(item);
        this.items.add(item);
        this.notifyObservers(item.getDescription() + " has been added");
    }

    public void replaceItem(int index, CustomizableItem item) {
        Objects.requireNonNull(item);
        this.items.set(index, item);
        this.notifyObservers("Item updated to " + item.getDescription());
    }

    public void removeItem(int index) {
        CustomizableItem removed = this.items.remove(index);
        this.notifyObservers(removed.getDescription() + " has been removed");
    }

    public String getOrderId() {
        return this.orderId;
    }

    public List<CustomizableItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getTotal() {
        double total = 0.0;
        for (CustomizableItem item : items) {
            total += item.getPriceWithTax();
        }
        return total;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus newStatus) {
        Objects.requireNonNull(newStatus);
        if (this.status == newStatus) {
            return;
        }
        this.status = newStatus;
        this.notifyObservers("Order status updated to " + this.status);
    }

    public void checkout(Payable paymentMethod) {
        try {
            paymentMethod.processPayment(this.getTotal());
            this.setStatus(OrderStatus.PAID);
        } catch (InsufficientBalanceException e) {
            System.out.println("Checkout failed. " + e.getMessage());
        }

    }

    @Override
    public void addObserver(OrderObserver observer) {
        Objects.requireNonNull(observer);
        this.observers.add(observer);
    }

    @Override
    public void removeObserver(OrderObserver observer) {
        Objects.requireNonNull(observer);
        this.observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.onOrderUpdated(this, message);
        }
    }

}
