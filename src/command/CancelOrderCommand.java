package command;

import decorator.TShirtDecorator;
import enums.OrderStatus;
import order.Order;

public class CancelOrderCommand implements OrderCommand {
    private Order order;

    public CancelOrderCommand(Order order) {
        this.order = order;
    }

    @Override
    public boolean execute() {
        if (order.getStatus() != OrderStatus.NEW && order.getStatus() != OrderStatus.CUSTOMIZED) {
            return false;
        }
        order.setStatus(OrderStatus.CANCELLED);
        return true;
    }

    @Override
    public void undo() {
        boolean customized = order.getItems().stream()
                .anyMatch(item -> item instanceof TShirtDecorator);
        order.setStatus(customized ? OrderStatus.CUSTOMIZED : OrderStatus.NEW);
    }

    @Override
    public String getDescription() {
        return "Cancel the order";
    }
}
