package factory;

import enums.TShirtSize;
import product.PoloTShirt;
import product.TShirt;

public class PoloFactory extends TShirtFactory {
    @Override
    public TShirt createTShirt(TShirtSize size, String color) {
        return new PoloTShirt(size, color, 3);
    }
}
