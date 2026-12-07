package product;

import enums.TShirtSize;

public class PoloTShirt extends TShirt {
    private int buttonCount;

    public PoloTShirt(TShirtSize size, String color, int buttonCount) {
        super("Polo T-shirt", 24.99, size, color);
        this.buttonCount = buttonCount;
    }

    @Override
    public String getFitDetails() {
        return "Tailored collared fit with " + buttonCount + "-button placket";
    }

    @Override
    public String getDescription() {
        return super.getDescription();
    }
}
