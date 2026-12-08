package command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class OrderMenu {
    private Map<String, OrderCommand> options;
    private Deque<OrderCommand> history;

    public OrderMenu() {
        this.options = new HashMap<>();
        this.history = new ArrayDeque<>();
    }

    public void addOption(String key, OrderCommand command) {
        this.options.put(key, command);
    }

    public void select(String key) {
        OrderCommand command = this.options.get(key);
        if (command == null) {
            return;
        }
        if (!command.execute()) {
            System.out.println("That action is not possible right now");
            return;
        }
        this.history.push(command);
        if (command instanceof PlaceOrderCommand) {
            this.history.clear();
        }
    }

    public void printMenu() {
        for (Map.Entry<String, OrderCommand> entry : options.entrySet()) {
            System.out.println(entry.getKey() + ". " + entry.getValue().getDescription());
        }
    }

    public void undoLast() {
        if (!this.history.isEmpty()) {
            OrderCommand command = this.history.pop();
            command.undo();
        }
    }
}
