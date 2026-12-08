package app;

import command.AddTShirtCommand;
import command.CancelOrderCommand;
import command.CustomizeItemCommand;
import command.OrderMenu;
import command.PlaceOrderCommand;
import enums.TShirtSize;
import factory.CrewNeckFactory;
import factory.OversizedFactory;
import factory.PoloFactory;
import observer.ConsoleNotificationObserver;
import order.Order;
import order.OrderNumberGenerator;
import payment.BankCardPayment;
import payment.WalletPayment;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n--- First order ---");
        Order firstOrder = new Order(OrderNumberGenerator.getInstance().nextOrderId());
        firstOrder.addObserver(new ConsoleNotificationObserver("[Email]"));
        OrderMenu firstMenu = new OrderMenu();

        firstMenu.addOption("1", new AddTShirtCommand(firstOrder, new PoloFactory(), TShirtSize.M, "Black"));
        firstMenu.addOption("2", new AddTShirtCommand(firstOrder, new OversizedFactory(), TShirtSize.L, "White"));
        firstMenu.addOption("3", new CustomizeItemCommand(firstOrder, 1, "PRINT", "Logo", 5.00));
        firstMenu.addOption("4", new AddTShirtCommand(firstOrder, new CrewNeckFactory(), TShirtSize.S, "Blue"));
        firstMenu.addOption("5", new CustomizeItemCommand(firstOrder, 2, "FABRIC", "Organic Cotton", 3.00));
        firstMenu.addOption("6", new PlaceOrderCommand(firstOrder, new BankCardPayment("**** 1234", 200.00)));

        firstMenu.select("1"); // add polo
        firstMenu.select("2"); // add oversized
        firstMenu.select("3"); // print on the oversized
        firstMenu.select("4"); // add crew neck
        firstMenu.select("5"); // fabric on the crew neck
        firstMenu.undoLast(); // undo the fabric
        firstOrder.removeItem(0); // remove the polo
        firstMenu.select("6"); // place and pay

        System.out.printf("Total: $%.2f, status: %s%n", firstOrder.getTotal(), firstOrder.getStatus());

        System.out.println("\n--- Second order ---");
        Order secondOrder = new Order(OrderNumberGenerator.getInstance().nextOrderId());
        secondOrder.addObserver(new ConsoleNotificationObserver("[Screen]"));
        OrderMenu secondMenu = new OrderMenu();

        secondMenu.addOption("1", new AddTShirtCommand(secondOrder, new CrewNeckFactory(), TShirtSize.XL, "Red"));
        secondMenu.addOption("2", new CustomizeItemCommand(secondOrder, 0, "PACKAGING", "", 0));
        secondMenu.addOption("3", new CustomizeItemCommand(secondOrder, 0, "PRINT", "Logo", 5.00));
        secondMenu.addOption("4", new PlaceOrderCommand(secondOrder, new WalletPayment("W-001", 5.00)));
        secondMenu.addOption("5", new CancelOrderCommand(secondOrder));

        secondMenu.select("1"); // add crew neck
        secondMenu.select("2"); // gift wrap it
        secondMenu.select("3"); // print on top of the gift wrap
        secondMenu.select("4"); // payment fails
        secondMenu.select("5"); // cancel
        secondMenu.undoLast(); // undo the cancel

        System.out.printf("Total: $%.2f, status: %s%n", secondOrder.getTotal(), secondOrder.getStatus());
    }
}
