package decorator;

import product.CustomizableItem;

public class FabricDecorator extends TShirtDecorator {
    private static final String CATEGORY = "FABRIC";
    private String fabricGrade;
    private double extraCost;

    public FabricDecorator(CustomizableItem wrapped, String fabricGrade, double extraCost) {
        super(wrapped);
        this.fabricGrade = fabricGrade;
        this.extraCost = extraCost;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + Fabric (" + fabricGrade + ")";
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
