T-SHIRT ORDERING SYSTEM

CHOSEN PRODUCT
T-shirt


FEATURES
- Three T-shirt styles (Crew Neck, Polo, Oversized) in sizes S, M, L and XL, in a chosen colour.
- Customizations: print, fabric upgrade and gift wrap. They can be combined in any order,
  with one of each kind per T-shirt.
- Orders: add, customize and remove items, and calculate the total including 12% tax.
- Undo: adding, customizing and cancelling can be undone until the order is placed.
- Payment by bank card or digital wallet. If the balance is insufficient, the payment
  fails and the order stays open.
- Cancellation of an order that has not been placed.
- Notifications on the console when an order's items or status change.


CREATIONAL DESIGN PATTERNS

Singleton (OrderNumberGenerator)
Ensures there is only one ID generator, so all order IDs come from one counter and two
orders cannot receive the same ID during a run.

Factory Method (TShirtFactory and its subclasses)
TShirtFactory declares createTShirt(), and each concrete factory creates its own type of
T-shirt. Code that orders a T-shirt does not depend on the concrete T-shirt classes.


STRUCTURAL DESIGN PATTERN

Decorator (TShirtDecorator and its subclasses)
Customizes T-shirts at runtime by wrapping them. Customizations can be combined without
creating a separate class for every combination.


BEHAVIORAL DESIGN PATTERNS

Strategy (Payable, BankCardPayment, WalletPayment)
Each payment method implements processPayment() in its own class. Order depends only on
the Payable interface, so payment methods are interchangeable.

Command (OrderCommand, OrderMenu)
Decouples the object that triggers an action (OrderMenu) from the logic that performs it.
Keeping a history of commands also makes undo possible.

Observer (OrderObserver, Order)
Notifies all registered channels when an order changes. Order does not need to know the
concrete observer classes.


GIT LOG USERNAMES AND STUDENT IDS
taeho                     -  00015520
Mukhammadyusuf Khakimov   -  00022218
rahmatov-abdullaxon       -  00023919
