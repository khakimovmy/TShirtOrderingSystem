package command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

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
        if (command != null) {
            command.execute();
            this.history.push(command);
        }

    }

    public void printMenu() {
        for (String : options) {
            System.out.println(option.getKey());
        }

    }
}
