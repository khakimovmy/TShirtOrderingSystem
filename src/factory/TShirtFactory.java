package factory;

import enums.TShirtSize;
import product.TShirt;

public abstract class TShirtFactory {
    public abstract TShirt createTShirt(TShirtSize size, String color);

    public TShirt orderTShirt(TShirtSize size, String color) {
        return createTShirt(size, color);
    }
}
