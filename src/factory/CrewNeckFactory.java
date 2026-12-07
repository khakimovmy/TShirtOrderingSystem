package factory;

import enums.TShirtSize;
import product.CrewNeckTShirt;
import product.TShirt;

public class CrewNeckFactory extends TShirtFactory {
    @Override
    public TShirt createTShirt(TShirtSize size, String color) {
        return new CrewNeckTShirt(size, color, "Standard Ribbed");
    }
}
