package decorator;

import product.CustomizableItem;

public class PrintDecorator extends TShirtDecorator {
    private static final String CATEGORY = "PRINT";
    private String printType;
    private double extraCost;

    public PrintDecorator (CustomizableItem wrapped, String printType, double extraCost) {
        super(wrapped);
        this.printType = printType;
        this.extraCost = extraCost;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Print (" + printType + ")";
    }

    @Override
    public double getPrice() {
        return roundToTwoDecimals(wrapped.getPrice() + extraCost);
    }

    @Override
    public boolean hasCategory(String category) {
        return CATEGORY.equalsIgnoreCase(category) || wrapped.hasCategory(category);
    }
}
