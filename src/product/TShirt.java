package product;

import enums.TShirtSize;

public abstract class TShirt  implements CustomizableItem {
    private String modelName;
    private double basePrice;
    private TShirtSize size;
    private String color;

    public TShirt(String modelName, double basePrice, TShirtSize size, String color) {
        this.modelName = modelName;
        this.basePrice = basePrice;
        this.size = size;
        this.color = color;
    }

    protected double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    @Override
    public double getPrice() {
        return roundToTwoDecimals(basePrice);
    }

    @Override
    public double getPriceWithTax() {
        return roundToTwoDecimals(getPrice() * 1.12);
    }

    @Override
    public String getDescription() {
        return modelName + " (" + size + ", " + color + ", " + getFitDetails() + ")";
    }

    @Override
    public boolean hasCategory(String category) {
        return false;
    }

    public abstract String getFitDetails();
}
