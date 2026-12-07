package decorator;

import product.CustomizableItem;

public class GiftWrapDecorator extends TShirtDecorator {
    private static final String CATEGORY = "PACKAGING";
    private static final double PRICE = 4.50;

    public GiftWrapDecorator(CustomizableItem wrapped) {
        super(wrapped);
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Gift Wrap";
    }

    @Override
    public double getPrice() {
        return roundToTwoDecimals(wrapped.getPrice() + PRICE);
    }

    @Override
    public boolean hasCategory(String category) {
        return CATEGORY.equalsIgnoreCase(category) || wrapped.hasCategory(category);
    }
}
