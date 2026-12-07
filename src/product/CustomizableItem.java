package product;

public interface CustomizableItem {
    String getDescription();
    double getPrice();
    double getPriceWithTax();
    boolean hasCategory(String category);
}
