package product;

import enums.TShirtSize;

public class CrewNeckTShirt extends TShirt {
    private String collarRibbing;

    public CrewNeckTShirt(TShirtSize size, String color, String collarRibbing) {
        super("Crew Neck T-Shirt", 20.00, size, color);
        this.collarRibbing = collarRibbing;
    }

    @Override
    public String getFitDetails() {
        return "Regular fit with " + collarRibbing + " collar ribbing";
    }

    @Override
    public String getDescription() {
        return super.getDescription();
    }
}
