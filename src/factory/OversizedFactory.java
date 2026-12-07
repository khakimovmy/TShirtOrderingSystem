package factory;

import enums.TShirtSize;
import product.OversizedTShirt;
import product.TShirt;

public class OversizedFactory extends TShirtFactory {
    @Override
    public TShirt createTShirt(TShirtSize size, String color) {
        return new OversizedTShirt(size, color, true);
    }
}
