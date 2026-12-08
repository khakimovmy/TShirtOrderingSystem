package command;

import enums.OrderStatus;
import order.Order;
import payment.Payable;

public class PlaceOrderCommand implements OrderCommand {
    private Order order;
    private Payable paymentMethod;

    public PlaceOrderCommand(Order order, Payable paymentMethod) {
        this.order = order;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public boolean execute() {
        if (order.getStatus() != OrderStatus.NEW && order.getStatus() != OrderStatus.CUSTOMIZED) {
            return false;
        }
        if (order.getItems().isEmpty()) {
            return false;
        }
        order.checkout(paymentMethod);
        if (order.getStatus() != OrderStatus.PAID) {
            return false;
        }
        order.setStatus(OrderStatus.PLACED);
        return true;
    }

    @Override
    public void undo() {
    }

    @Override
    public String getDescription() {
        return "Place the order";
    }

}
