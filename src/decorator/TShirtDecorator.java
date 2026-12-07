package decorator;

import product.CustomizableItem;

public abstract class TShirtDecorator implements CustomizableItem {
    protected CustomizableItem wrapped;

    public TShirtDecorator(CustomizableItem wrapped) {
        this.wrapped = wrapped;
    }

    public CustomizableItem unwrap() {
        return wrapped;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription();
    }

    @Override
    public double getPrice() {
        return roundToTwoDecimals(wrapped.getPrice());
    }

    @Override
    public double getPriceWithTax() {
        return roundToTwoDecimals(getPrice() * 1.12);
    }

    @Override
    public boolean hasCategory(String category) {
        return wrapped.hasCategory(category);
    }

    protected double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
