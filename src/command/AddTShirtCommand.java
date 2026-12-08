package command;

import enums.OrderStatus;
import enums.TShirtSize;
import factory.TShirtFactory;
import order.Order;

public class AddTShirtCommand implements OrderCommand {
    private Order order;
    private TShirtFactory factory;
    private TShirtSize size;
    private String color;

    public AddTShirtCommand(Order order, TShirtFactory factory, TShirtSize size, String color) {
        this.order = order;
        this.factory = factory;
        this.size = size;
        this.color = color;
    }

    @Override
    public boolean execute() {
        if (order.getStatus() != OrderStatus.NEW && order.getStatus() != OrderStatus.CUSTOMIZED) {
            return false;
        }
        order.addItem(factory.orderTShirt(size, color));
        return true;
    }

    @Override
    public void undo() {
        order.removeItem(order.getItems().size() - 1);
    }

    @Override
    public String getDescription() {
        return "Add " + size + " " + color + " T-shirt";
    }

}
