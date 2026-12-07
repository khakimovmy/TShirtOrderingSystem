package product;

import enums.TShirtSize;

public class OversizedTShirt extends TShirt {
    private boolean dropShoulder;

    public OversizedTShirt(TShirtSize size, String color, boolean dropShoulder) {
        super("Oversized T-shirt", 22.99, size, color);
        this.dropShoulder = dropShoulder;
    }

    @Override
    public String getFitDetails() {
        if (dropShoulder) {
            return "Relaxed boxy fit with drop-shoulder";
        } else {
            return "Relaxed boxy fit with standard shoulder";
        }
    }

    @Override
    public String getDescription() {
        return super.getDescription();
    }
}
