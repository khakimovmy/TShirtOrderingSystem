package command;

import decorator.FabricDecorator;
import decorator.GiftWrapDecorator;
import decorator.PrintDecorator;
import decorator.TShirtDecorator;
import enums.OrderStatus;
import order.Order;
import product.CustomizableItem;

public class CustomizeItemCommand implements OrderCommand {
    private final Order order;
    private final int itemIndex;
    private final String decoratorType;
    private final String optionValue;
    private final double extraCost;
    private CustomizableItem previousItem;

    public CustomizeItemCommand(Order order, int itemIndex, String decoratorType,
            String optionValue, double extraCost) {
        this.order = order;
        this.itemIndex = itemIndex;
        this.decoratorType = decoratorType;
        this.optionValue = optionValue;
        this.extraCost = extraCost;
    }

    @Override
    public boolean execute() {
        if (order.getStatus() != OrderStatus.NEW && order.getStatus() != OrderStatus.CUSTOMIZED) {
            return false;
        }
        if (itemIndex < 0 || itemIndex >= order.getItems().size()) {
            return false;
        }
        CustomizableItem current = order.getItems().get(itemIndex);
        if (current.hasCategory(decoratorType)) {
            return false;
        }

        CustomizableItem decorated = switch (decoratorType) {
            case "PRINT" -> new PrintDecorator(current, optionValue, extraCost);
            case "FABRIC" -> new FabricDecorator(current, optionValue, extraCost);
            case "PACKAGING" -> new GiftWrapDecorator(current);
            default -> throw new IllegalArgumentException("Unknown decorator: " + decoratorType);
        };

        previousItem = current;
        order.replaceItem(itemIndex, decorated);
        order.setStatus(OrderStatus.CUSTOMIZED);
        return true;
    }

    @Override
    public void undo() {
        order.replaceItem(itemIndex, previousItem);
        boolean customized = order.getItems().stream()
                .anyMatch(item -> item instanceof TShirtDecorator);
        order.setStatus(customized ? OrderStatus.CUSTOMIZED : OrderStatus.NEW);
    }

    @Override
    public String getDescription() {
        return "Add " + decoratorType.toLowerCase() + " to item " + (itemIndex + 1);
    }
}
